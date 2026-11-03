// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.product;

// CategoryMapper: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.category.CategoryMapper;
// PageResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.common.PageResponse;
// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;
// Set: Tập hợp loại phần tử trùng.
import java.util.Set;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// Service: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Service;
// Transactional: Mở/ghép transaction qua proxy Spring.
import org.springframework.transaction.annotation.Transactional;
// ResponseStatusException: Lỗi nghiệp vụ mang HTTP status.
import org.springframework.web.server.ResponseStatusException;

@Service // Spring tạo một bean service dùng lại giữa các request.
public class ProductService { // Khai báo class ProductService; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final ProductMapper mapper; // Mapper phụ trách SQL sản phẩm.
    private final CategoryMapper categories; // Dùng kiểm tra khóa ngoại ở mức nghiệp vụ.
    public ProductService(ProductMapper mapper, CategoryMapper categories) { // Constructor injection tường minh.
        this.mapper = mapper; // Ghi dependency do Spring truyền vào.
        this.categories = categories; // Không tự new mapper vì cần proxy MyBatis.
    } // Kết thúc constructor.
    @Transactional(readOnly = true) // Giới hạn transaction ở use case đọc.
    public PageResponse<ProductResponse> list(String keyword, Long categoryId, BigDecimal min, BigDecimal max, String sort, String direction, int page, int size) { // Đọc trang và COUNT cùng bộ lọc.
        if (!Set.of("id", "name", "price").contains(sort)) { // Allowlist chặn tên cột tùy ý từ client.
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "sort chỉ nhận id, name hoặc price"); // Dừng trước khi query.
        } // Kết thúc kiểm tra sort.
        if (!Set.of("asc", "desc").contains(direction)) { // Quy ước input viết thường, tài liệu API ghi rõ.
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "direction chỉ nhận asc hoặc desc"); // Trả 400 cho typo.
        } // Kết thúc kiểm tra hướng sort.
        if ((min != null && min.signum() < 0) || (max != null && max.signum() < 0) || (min != null && max != null && min.compareTo(max) > 0)) { // Cận giá phải không âm và đúng thứ tự.
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Khoảng giá không hợp lệ"); // Tránh query vô nghĩa.
        } // Kết thúc kiểm tra khoảng giá.
        String text = keyword.trim(); // Chuẩn hóa keyword nhưng giữ nguyên ý nghĩa wildcard LIKE.
        var rows = mapper.search(text, categoryId, min, max, sort, direction.equals("desc"), size, (long) (page - 1) * size); // Offset dùng long để tránh tràn int.
        var content = rows.stream().map(this::toResponse).toList(); // Mapping từng dòng bằng method Java.
        return new PageResponse<>(content, page, size, mapper.count(text, categoryId, min, max)); // COUNT và content có cùng filter.
    } // Kết thúc list.
    @Transactional(readOnly = true) // Đọc chi tiết vẫn nằm trong transaction.
    public ProductResponse get(Long id) { // Đọc Product còn hiển thị trong catalog; thiếu hoặc đã ẩn trả 404.
        Product row = mapper.findById(id).orElseThrow(this::notFound); // ID không có trả 404.
        if (!row.isActive()) { throw notFound(); } // Soft delete không xuất hiện ở catalog.
        if (categories.findById(row.getCategoryId()).filter(category -> category.isActive()).isEmpty()) { throw notFound(); } // Catalog ẩn danh mục thì chi tiết cũng trả 404, nhất quán với danh sách.
        return toResponse(row); // Không trả trực tiếp model database.
    } // Kết thúc get.
    @Transactional // INSERT và mọi kiểm tra thuộc một use case.
    public ProductResponse create(ProductRequest request) { // Tạo tài nguyên theo nghiệp vụ.
        requireCategory(request.getCategoryId()); // Kiểm tra danh mục tồn tại và active trước khi tạo.
        Product row = new Product(); // Chưa có ID cho tới khi SQL INSERT hoàn thành.
        apply(row, request); // Chép các field được phép từ request.
        row.setActive(true); // Client không được tự quyết định trạng thái khi tạo.
        mapper.insert(row); // Generated key được ghi vào row.id.
        return get(row.getId()); // Query JOIN để response có categoryName thật.
    } // Kết thúc create.
    @Transactional // Giữ khóa product đến khi UPDATE commit.
    public ProductResponse update(Long id, ProductRequest request) { // Cập nhật bằng SQL tường minh.
        Product row = mapper.lockById(id).orElseThrow(this::notFound); // Admin sửa kho cũng phải cùng cơ chế khóa với Order.
        if (!row.isActive()) { throw notFound(); } // Không sửa bản ghi đã ẩn.
        requireCategory(request.getCategoryId()); // Danh mục mới cũng phải hợp lệ.
        apply(row, request); // Chỉ đổi object Java ở bước này.
        mapper.update(row); // Đây mới là bước thực sự ghi xuống database.
        return get(id); // Lấy response nhất quán với query đọc.
    } // Kết thúc update.
    @Transactional // Khóa tránh delete xen giữa luồng đặt/sửa sản phẩm.
    public void delete(Long id) { // Soft delete, giữ lịch sử/FK.
        mapper.lockById(id).orElseThrow(this::notFound); // Không hard delete để bảo toàn FK lịch sử.
        if (mapper.deactivate(id) != 1) { throw notFound(); } // 0 dòng nghĩa là đã inactive hoặc không tồn tại.
    } // Kết thúc delete.
    private void requireCategory(Long id) { // Kiểm Category tồn tại và active trước khi ghi Product.
        categories.findById(id).filter(category -> category.isActive()).orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Danh mục không tồn tại hoặc đã ngừng sử dụng")); // Validation nghiệp vụ khác @NotNull.
    } // Kết thúc kiểm tra danh mục.
    private void apply(Product row, ProductRequest request) { // Copy input hợp lệ vào Product, chưa thực hiện SQL.
        row.setCategoryId(request.getCategoryId()); // FK đã được kiểm tra.
        row.setName(request.getName().trim()); // Bỏ khoảng trắng thừa ngoài tên.
        row.setDescription(request.getDescription() == null ? null : request.getDescription().trim()); // Giữ null nếu không có mô tả.
        row.setPrice(request.getPrice()); // BigDecimal giữ chính xác tiền.
        row.setStockQuantity(request.getStockQuantity()); // Đây là tồn khả dụng mà nhân viên nhập.
    } // Kết thúc mapping input.
    private ProductResponse toResponse(Product row) { // Mapping model thành DTO bằng constructor.
        return new ProductResponse(row.getId(), row.getCategoryId(), row.getCategoryName(), row.getName(), row.getDescription(), row.getPrice(), row.getStockQuantity()); // Chọn field công khai bằng constructor thường.
    } // Kết thúc mapping output.
    private ResponseStatusException notFound() { // Tạo lỗi 404 dùng cho sản phẩm không có trong catalog.
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy sản phẩm đang kinh doanh"); // Dùng chung thông báo cho ID thiếu/inactive.
    } // Kết thúc factory lỗi.
} // Kết thúc ProductService.

