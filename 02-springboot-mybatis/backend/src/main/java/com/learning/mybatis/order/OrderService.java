// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// CategoryMapper: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.category.CategoryMapper;
// PageResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.common.PageResponse;
// Customer: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.customer.Customer;
// CustomerMapper: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.customer.CustomerMapper;
// Product: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.product.Product;
// ProductMapper: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.product.ProductMapper;
// CurrentUser: Helper lấy ID và quyền của người gọi.
import com.learning.mybatis.security.CurrentUser;
// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;
// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;
// ArrayList: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.ArrayList;
// Collection: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Collection;
// HashSet: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.HashSet;
// List: Danh sách có thứ tự.
import java.util.List;
// Map: Tra giá trị theo khóa.
import java.util.Map;
// Objects: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Objects;
// Function: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.function.Function;
// Collectors: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.stream.Collectors;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// Service: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Service;
// Transactional: Mở/ghép transaction qua proxy Spring.
import org.springframework.transaction.annotation.Transactional;
// ResponseStatusException: Lỗi nghiệp vụ mang HTTP status.
import org.springframework.web.server.ResponseStatusException;

@Service // Use case nhiều bảng cần một nơi điều phối transaction.
public class OrderService { // Khai báo class OrderService; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final OrderMapper orders; // SQL orders và order_details.
    private final ProductMapper products; // Khóa/trừ/hoàn tồn kho.
    private final CustomerMapper customers; // Xác định chủ đơn.
    private final CategoryMapper categories; // Kiểm tra sản phẩm còn trong danh mục đang bán.
    private final CurrentUser current; // User và quyền lấy từ SecurityContext.
    public OrderService(OrderMapper orders, ProductMapper products, CustomerMapper customers, CategoryMapper categories, CurrentUser current) { // Nhận dependency/cấu hình và gán vào field để object sẵn sàng hoạt động.
        this.orders = orders; // Gán mapper đơn.
        this.products = products; // Gán mapper sản phẩm.
        this.customers = customers; // Gán mapper khách.
        this.categories = categories; // Gán mapper danh mục.
        this.current = current; // Gán helper danh tính.
    } // Kết thúc constructor.
    @Transactional // Mọi thay đổi kho, order cha, details cùng commit hoặc cùng rollback.
    public OrderResponse create(OrderRequest request) { // Tạo tài nguyên theo nghiệp vụ.
        Customer customer = customerForCreate(request.getCustomerId()); // USER tự đặt; staff/admin có thể đặt hộ.
        if (!customer.isActive()) { throw error(HttpStatus.CONFLICT, "Khách hàng đã ngừng hoạt động"); } // Không nhận đơn mới cho hồ sơ bị ẩn.
        var ids = new HashSet<Long>(); // Một sản phẩm chỉ có một dòng detail trong một đơn.
        for (OrderItemRequest item : request.getItems()) { // Kiểm duplicate trước khi khóa và ghi kho.
            if (item == null || !ids.add(item.getProductId())) { throw error(HttpStatus.BAD_REQUEST, "Mặt hàng không được null hoặc trùng productId"); } // Cặp order/product cũng có UNIQUE ở DB.
        } // Kết thúc kiểm danh sách.
        Map<Long, Product> locked = lockProducts(ids); // SQL khóa toàn bộ theo ID tăng dần, độc lập thứ tự giỏ hàng.
        List<OrderDetail> details = new ArrayList<>(); // Tập snapshot chuẩn bị lưu cùng order.
        BigDecimal total = BigDecimal.ZERO; // Tiền luôn dùng BigDecimal.
        for (OrderItemRequest item : request.getItems()) { // Xử lý từng sản phẩm khách mua.
            Product product = locked.get(item.getProductId()); // Lấy đúng object đã lock, không SELECT lại ngoài lock.
            requireSellable(product); // Sản phẩm/danh mục phải đang kinh doanh.
            if (product.getStockQuantity() < item.getQuantity()) { throw error(HttpStatus.CONFLICT, "Không đủ tồn kho: " + product.getName()); } // Không bán âm kho.
            products.updateStock(product.getId(), product.getStockQuantity() - item.getQuantity()); // UPDATE chạy ngay; nếu dòng sau lỗi, transaction rollback cả UPDATE này.
            OrderDetail detail = new OrderDetail(); // Một dòng đại diện một sản phẩm và số lượng.
            detail.setProductId(product.getId()); // FK sản phẩm.
            detail.setProductName(product.getName()); // Snapshot tên lúc đặt.
            detail.setQuantity(item.getQuantity()); // Số lượng đã kiểm tra.
            detail.setUnitPrice(product.getPrice()); // Giá lấy từ DB, không tin giá client.
            details.add(detail); // Chưa có orderId cho tới khi insert đơn cha.
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()))); // Cộng thành tiền dòng vào tổng.
        } // Kết thúc xử lý giỏ hàng.
        OrderRow order = new OrderRow(); // Object biểu diễn đơn cha.
        order.setCustomerId(customer.getId()); // Chốt chủ đơn sau khi kiểm ownership.
        order.setShippingAddress(request.getShippingAddress().trim()); // Lưu snapshot địa chỉ nhận.
        order.setNote(request.getNote()); // Ghi chú tùy chọn.
        order.setStatus(OrderStatus.PENDING.name()); // Client không được tự tạo đơn DELIVERED.
        order.setTotalAmount(total); // Tổng do backend tự tính.
        orders.insert(order); // Generated key ghi vào order.id.
        for (OrderDetail detail : details) { // Có ID cha rồi mới ghi FK cho detail.
            detail.setOrderId(order.getId()); // Liên kết một-nhiều.
            orders.insertDetail(detail); // MyBatis không có JPA cascade nên phải INSERT tường minh.
        } // Nếu insert bất kỳ detail lỗi, mọi thao tác trước đều rollback.
        return response(order.getId()); // Đọc lại dữ liệu thực đã ghi để trả cho client.
    } // Kết thúc create.
    @Transactional(readOnly = true) // Xem chi tiết luôn kiểm quyền sở hữu.
    public OrderResponse get(Long id) { // Đọc một đơn sau khi kiểm quyền xem toàn bộ hoặc quyền sở hữu.
        OrderRow row = orders.findById(id).orElseThrow(this::notFound); // Đơn không có trả 404.
        ensureAccess(row); // Biết ID không đồng nghĩa được xem đơn.
        return response(id); // Lấy details trong một query riêng.
    } // Kết thúc get.
    @Transactional(readOnly = true) // Danh sách dùng summary để tránh query details cho từng dòng.
    public PageResponse<OrderSummaryResponse> list(boolean mine, Long customerId, String status, LocalDateTime from, LocalDateTime to, int page, int size) { // Đọc trang và COUNT cùng bộ lọc.
        Long filterCustomer = customerId; // Staff/admin có thể lọc theo khách.
        if (mine || !current.has("ORDER_READ_ALL")) { filterCustomer = ownCustomer().getId(); } // USER luôn bị ép về hồ sơ của mình dù truyền ID khác.
        if (status != null) { parseStatus(status); } // Status sai trả 400 thay vì silently không có kết quả.
        if (from != null && to != null && !from.isBefore(to)) { throw error(HttpStatus.BAD_REQUEST, "from phải nhỏ hơn to"); } // Khoảng thời gian nửa mở [from,to).
        var rows = orders.search(filterCustomer, status, from, to, size, (long) (page - 1) * size); // Một query summary có JOIN tên khách.
        var content = rows.stream().map(row -> new OrderSummaryResponse(row.getId(), row.getCustomerId(), row.getCustomerName(), row.getStatus(), row.getTotalAmount(), row.getCreatedAt())).toList(); // Mapping không truy cập DB trong vòng lặp.
        return new PageResponse<>(content, page, size, orders.count(filterCustomer, status, from, to)); // COUNT dùng cùng filter.
    } // Kết thúc list.
    @Transactional // Khóa Order trước, sau đó khóa Product theo ID tăng dần.
    public OrderResponse updateStatus(Long id, OrderStatus target) { // Khóa đơn rồi kiểm chuyển trạng thái và tác động kho.
        OrderRow order = orders.lockById(id).orElseThrow(this::notFound); // Hai request hủy cùng đơn phải tuần tự.
        OrderStatus old = OrderStatus.valueOf(order.getStatus()); // Dữ liệu DB có CHECK đảm bảo tên hợp lệ.
        if (!old.canMoveTo(target)) { throw error(HttpStatus.CONFLICT, "Không thể chuyển từ " + old + " sang " + target); } // State machine giữ đúng quy trình nghiệp vụ.
        if (old == target) { return response(id); } // Gọi lặp không hoàn/trừ kho thêm.
        if (target == OrderStatus.CANCELLED || old == OrderStatus.CANCELLED) { // Chỉ hai nhóm chuyển trạng thái này tác động kho.
            var details = orders.details(id); // Snapshot quantity của đơn.
            var locked = lockProducts(details.stream().map(OrderDetail::getProductId).toList()); // Mọi luồng cùng thứ tự khóa.
            if (old == OrderStatus.CANCELLED && !customers.findById(order.getCustomerId()).orElseThrow(this::notFound).isActive()) { throw error(HttpStatus.CONFLICT, "Không thể khôi phục đơn của khách inactive"); } // Khôi phục cũng là nhận lại đơn.
            for (OrderDetail detail : details) { // Duyệt các mặt hàng cần hoàn/trừ.
                Product product = locked.get(detail.getProductId()); // Object sau SELECT FOR UPDATE.
                int stock; // Tồn mới được tính theo nhánh nghiệp vụ.
                if (target == OrderStatus.CANCELLED) { // Hủy trước khi giao thì hoàn tồn khả dụng.
                    stock = Math.addExact(product.getStockQuantity(), detail.getQuantity()); // Phát hiện tràn số thay vì để âm.
                } else { // CANCELLED -> PENDING là khôi phục.
                    requireSellable(product); // Sản phẩm ngừng bán không được khôi phục để bán lại.
                    if (product.getStockQuantity() < detail.getQuantity()) { throw error(HttpStatus.CONFLICT, "Không đủ kho để khôi phục đơn"); } // Có thể kho đã bán cho người khác.
                    stock = product.getStockQuantity() - detail.getQuantity(); // Giữ lại hàng cho đơn được mở lại.
                } // Kết thúc tính tồn.
                products.updateStock(product.getId(), stock); // UPDATE thật, không trông chờ dirty checking.
            } // Nếu bất kỳ dòng lỗi, rollback toàn bộ phần hoàn/trừ.
        } // Kết thúc xử lý kho.
        orders.updateStatus(id, target.name()); // Ghi trạng thái sau khi nghiệp vụ kho thành công.
        return response(id); // Trả trạng thái và details sau cập nhật.
    } // Kết thúc updateStatus.
    public OrderStatus parseStatus(String text) { // Đổi text thành OrderStatus; tên không hợp lệ trả 400.
        try { return OrderStatus.valueOf(text); } // API quy ước enum chữ hoa.
        catch (IllegalArgumentException exception) { throw error(HttpStatus.BAD_REQUEST, "Trạng thái đơn hàng không hợp lệ"); } // Không biến enum sai thành lỗi 500.
    } // Kết thúc parseStatus.
    private Customer customerForCreate(Long requestedId) { // Suy Customer từ token hoặc quyền đặt hộ.
        if (current.has("ORDER_WRITE_ALL")) { // Nhân viên có thể thao tác khách vãng lai.
            if (requestedId == null) { throw error(HttpStatus.BAD_REQUEST, "STAFF/ADMIN phải truyền customerId khi đặt hộ"); } // Không đoán hồ sơ khách khi đặt hộ.
            return customers.findById(requestedId).orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Không tìm thấy khách hàng")); // FK có tồn tại chưa đủ, create còn kiểm active.
        } // Kết thúc nhánh đặt hộ.
        Customer own = ownCustomer(); // Lấy bằng userId từ token.
        if (requestedId != null && !Objects.equals(requestedId, own.getId())) { throw error(HttpStatus.FORBIDDEN, "Không được đặt đơn cho khách hàng khác"); } // Chặn IDOR/giả customerId.
        return own; // USER có thể bỏ trống customerId.
    } // Kết thúc resolve customer.
    private Customer ownCustomer() { return customers.findByUserId(current.id()).orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Tài khoản chưa có hồ sơ khách hàng")); } // Hồ sơ được tự tạo khi register.
    private void ensureAccess(OrderRow row) { // Kiểm ownership bên cạnh authentication.
        if (!current.has("ORDER_READ_ALL") && !Objects.equals(ownCustomer().getId(), row.getCustomerId())) { throw error(HttpStatus.FORBIDDEN, "Bạn chỉ được xem đơn của mình"); } // Ownership bổ sung cho authentication.
    } // Kết thúc kiểm quyền dữ liệu.
    private Map<Long, Product> lockProducts(Collection<Long> ids) { // Khóa nhiều Product theo thứ tự cố định.
        var rows = products.lockAll(ids); // ORDER BY id FOR UPDATE nằm trong XML.
        var result = rows.stream().collect(Collectors.toMap(Product::getId, Function.identity())); // Truy cập theo productId khi duyệt items.
        if (result.size() != new HashSet<>(ids).size()) { throw error(HttpStatus.NOT_FOUND, "Có sản phẩm không tồn tại"); } // Không tiếp tục nếu query thiếu bất kỳ ID.
        return result; // Map chỉ chứa các dòng đã khóa.
    } // Kết thúc lockProducts.
    private void requireSellable(Product product) { // Kiểm Product/category còn bán.
        if (!product.isActive()) { throw error(HttpStatus.CONFLICT, "Sản phẩm đã ngừng kinh doanh"); } // Bảo vệ request dùng ID cũ.
        if (categories.findById(product.getCategoryId()).filter(category -> category.isActive()).isEmpty()) { throw error(HttpStatus.CONFLICT, "Danh mục đã ngừng sử dụng"); } // Catalog inactive không nhận đơn mới.
    } // Kết thúc kiểm trạng thái kinh doanh.
    private OrderResponse response(Long id) { // Đọc Order/details và tạo DTO chi tiết.
        OrderRow row = orders.findById(id).orElseThrow(this::notFound); // JOIN lấy tên khách.
        var details = orders.details(id).stream().map(detail -> new OrderDetailResponse(detail.getProductId(), detail.getProductName(), detail.getQuantity(), detail.getUnitPrice(), detail.getUnitPrice().multiply(BigDecimal.valueOf(detail.getQuantity())))).toList(); // Thành tiền dùng snapshot, không dùng giá catalog.
        return new OrderResponse(row.getId(), row.getCustomerId(), row.getCustomerName(), row.getShippingAddress(), row.getNote(), row.getStatus(), row.getTotalAmount(), row.getCreatedAt(), details); // Mapping response rõ ràng bằng constructor.
    } // Kết thúc mapping order.
    private ResponseStatusException notFound() { return error(HttpStatus.NOT_FOUND, "Không tìm thấy đơn hàng"); } // Lỗi thiếu đơn.
    private ResponseStatusException error(HttpStatus status, String detail) { return new ResponseStatusException(status, detail); } // Tạo exception có status cụ thể.
} // Kết thúc OrderService.

