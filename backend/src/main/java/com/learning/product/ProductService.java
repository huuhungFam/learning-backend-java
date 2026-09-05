package com.learning.product;

import com.learning.category.Category;
import com.learning.category.CategoryRepository;
import com.learning.common.dto.PageResponse;
import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * PRODUCT SERVICE - XỬ LÝ NGHIỆP VỤ SẢN PHẨM
 * Nơi tập trung toàn bộ logic Thêm, Sửa, Xóa và Lấy danh sách sản phẩm.
 * Điểm đặc biệt của Service này là nó phải làm việc liên vùng với CategoryRepository 
 * vì mỗi Product luôn phải thuộc về một Category nào đó.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private static final java.util.Set<String> ALLOWED_SORT_FIELDS =
            java.util.Set.of("id", "name", "price", "stockQuantity", "createdAt");

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    /**
     * LẤY DANH SÁCH SẢN PHẨM (CÓ PHÂN TRANG VÀ SẮP XẾP)
     * Tại sao không trả về List<Product>?
     * Hãy tưởng tượng Shopee có 100 triệu sản phẩm. Nếu bạn gọi hàm .findAll() và trả về List, 
     * Server và client đều có thể quá tải vì phải giữ và truyền một lượng dữ liệu quá lớn.
     * Giải pháp: Chia nhỏ ra từng "Trang", mỗi trang 10-20 sản phẩm. DB chỉ lấy đúng số lượng cần lấy.
     */
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getAll(int page, int size, String sortDir, String sortField) {
        if (!ALLOWED_SORT_FIELDS.contains(sortField)) {
            throw new AppException(ErrorCode.INVALID_REQUEST, "Trường sắp xếp không hợp lệ: " + sortField);
        }
        // BƯỚC 1: Xây dựng tiêu chí SẮP XẾP (Giá tăng dần, Tên A-Z, Ngày mới nhất...)
        Sort.Direction direction = parseSortDirection(sortDir);
        Sort sort = Sort.by(direction, sortField);
        
        // BƯỚC 2: Xây dựng tiêu chí PHÂN TRANG
        // LƯU Ý MẠNG SƯỜN: Spring JPA đếm trang bắt đầu từ số 0.
        // Nhưng UI của người dùng (Pagination Component) lại đếm trang từ số 1.
        // Do đó ta phải lấy (page - 1) để dịch thuật giữa ngôn ngữ Loài Người và ngôn ngữ Code.
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        // BƯỚC 3: Truy vấn chắt lọc từ Database. Trả về đúng x sản phẩm.
        Page<Product> productPage = productRepository.findAllByActiveTrueAndCategoryActiveTrue(pageable);
        
        // BƯỚC 4: Biến hình (Map) từ Entity thô (Chứa cả thông tin mật) sang DTO Response (Chỉ chứa thông tin cho khách hàng xem).
        return PageResponse.of(productPage.map(productMapper::toResponse));
    }

    /**
     * TÌM SẢN PHẨM THEO ID (XEM CHI TIẾT SẢN PHẨM)
     */
    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        Product product = productRepository.findByIdAndActiveTrueAndCategoryActiveTrue(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
        return productMapper.toResponse(product);
    }

    /**
     * TẠO MỚI SẢN PHẨM
     */
    @Transactional // Bảo vệ tính toàn vẹn nếu insert lỗi
    public ProductResponse create(ProductRequest request) {
        log.info("Bắt đầu quy trình tạo sản phẩm: {}", request.getName());
        
        // KIỂM TRA QUAN HỆ: Sản phẩm phải nằm trong 1 Danh mục.
        // Nếu người dùng truyền lên categoryId = 999 nhưng ID 999 không tồn tại, ta phải chặn đứng ngay.
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
        if (!category.isActive()) {
            throw new AppException(ErrorCode.CATEGORY_INACTIVE);
        }

        // Chuyển Request DTO thành Entity
        Product product = productMapper.toEntity(request);
        
        // Lắp ráp thẻ Danh mục vào Sản phẩm (Khai báo khóa ngoại ManyToOne)
        product.setCategory(category); 
        
        // Lưu và lấy ra đối tượng vừa tạo (Sẽ tự động được cấp 1 cái ID mới toanh từ Database)
        product = productRepository.save(product);
        
        log.info("Sản phẩm đã được đưa lên kệ thành công. ID: {}", product.getId());
        return productMapper.toResponse(product);
    }

    /**
     * CẬP NHẬT SẢN PHẨM (EDIT)
     */
    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        // Dùng cùng khóa với OrderService để không đọc tồn kho cũ trong lúc đặt/hủy đơn.
        Product product = productRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        // Logic đổi Category: Nếu khách đổi ID Danh mục, ta phải đi tìm lại Danh mục mới đó trong DB
        // Nếu không đổi, ta bỏ qua để tối ưu tốc độ.
        if (!product.getCategory().getId().equals(request.getCategoryId())) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
            if (!category.isActive()) {
                throw new AppException(ErrorCode.CATEGORY_INACTIVE);
            }
            product.setCategory(category);
        }

        // Đổ dữ liệu từ DTO đè vào Entity cũ
        productMapper.updateEntity(product, request);
        
        // Lưu lại bản nháp đã chỉnh sửa
        product = productRepository.save(product);
        return productMapper.toResponse(product);
    }

    /**
     * XÓA SẢN PHẨM (XÓA MỀM - SOFT DELETE)
     * Tại sao lại xóa mềm (active = false) mà không dùng hàm deleteById() để xóa vĩnh viễn?
     * => RỦI RO HỆ THỐNG: Nếu bạn xóa vĩnh viễn sản phẩm "Iphone 15" khỏi Database, 
     * khóa ngoại từ OrderDetail có thể ngăn việc xóa hoặc lịch sử hóa đơn sẽ mất tham chiếu sản phẩm.
     * Giải pháp: Xóa mềm. Chỉ giấu sản phẩm đi khỏi cửa hàng, nhưng dữ liệu vẫn còn trong DB để phục vụ Kế toán/Lịch sử.
     */
    @Transactional
    public void delete(Long id) {
        // Hibernate có thể UPDATE cả stock_quantity khi save entity. Phải khóa trước khi đọc
        // để soft delete không ghi đè tồn kho mà một đơn hàng vừa thay đổi.
        Product product = productRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
        
        product.setActive(false); // Chuyển trạng thái sang Ngừng kinh doanh
        productRepository.save(product);
        
        log.info("Đã giấu sản phẩm ID {} khỏi cửa hàng (Soft Delete).", id);
    }

    private Sort.Direction parseSortDirection(String sortDir) {
        if (sortDir.equalsIgnoreCase("asc")) {
            return Sort.Direction.ASC;
        }
        if (sortDir.equalsIgnoreCase("desc")) {
            return Sort.Direction.DESC;
        }
        throw new AppException(ErrorCode.INVALID_REQUEST, "sortDir chỉ nhận asc hoặc desc");
    }
}
