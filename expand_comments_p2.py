import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning"

files = {
    "product/ProductService.java": """package com.learning.product;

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

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    /**
     * LẤY DANH SÁCH SẢN PHẨM (CÓ PHÂN TRANG VÀ SẮP XẾP)
     * Tại sao không trả về List<Product>?
     * Hãy tưởng tượng Shopee có 100 triệu sản phẩm. Nếu bạn gọi hàm .findAll() và trả về List, 
     * RAM của Server sẽ nổ tung, và máy điện thoại của khách sẽ bị đơ vì nhận 1 cục Data quá lớn.
     * Giải pháp: Chia nhỏ ra từng "Trang", mỗi trang 10-20 sản phẩm.
     */
    public PageResponse<ProductResponse> getAll(int page, int size, String sortDir, String sortField) {
        // BƯỚC 1: Xây dựng tiêu chí SẮP XẾP (Giá tăng dần, Tên A-Z, Ngày mới nhất...)
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        
        // BƯỚC 2: Xây dựng tiêu chí PHÂN TRANG
        // LƯU Ý MẠNG SƯỜN: Spring JPA đếm trang bắt đầu từ số 0.
        // Nhưng UI của người dùng (Pagination Component) lại đếm trang từ số 1.
        // Do đó ta phải lấy (page - 1) để dịch thuật giữa ngôn ngữ Loài Người và ngôn ngữ Code.
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        // BƯỚC 3: Truy vấn chắt lọc từ Database. Trả về đúng x sản phẩm.
        Page<Product> productPage = productRepository.findAll(pageable);
        
        // BƯỚC 4: Biến hình (Map) từ Entity thô (Chứa cả thông tin mật) sang DTO Response (Chỉ chứa thông tin cho khách hàng xem).
        return PageResponse.of(productPage.map(productMapper::toResponse));
    }

    /**
     * TÌM SẢN PHẨM THEO ID (XEM CHI TIẾT SẢN PHẨM)
     */
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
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
        // Tìm sản phẩm gốc
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        // Logic đổi Category: Nếu khách đổi ID Danh mục, ta phải đi tìm lại Danh mục mới đó trong DB
        // Nếu không đổi, ta bỏ qua để tối ưu tốc độ.
        if (!product.getCategory().getId().equals(request.getCategoryId())) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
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
     * những Hóa Đơn cũ từng mua cái iPhone này sẽ bị dính lỗi NullPointerException vì 
     * không tìm thấy món hàng lúc in hóa đơn.
     * Giải pháp: Xóa mềm. Chỉ giấu sản phẩm đi khỏi cửa hàng, nhưng dữ liệu vẫn còn trong DB để phục vụ Kế toán/Lịch sử.
     */
    @Transactional
    public void delete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
        
        product.setActive(false); // Chuyển trạng thái sang Ngừng kinh doanh
        productRepository.save(product);
        
        log.info("Đã giấu sản phẩm ID {} khỏi cửa hàng (Soft Delete).", id);
    }
}
""",
    "category/CategoryService.java": """package com.learning.category;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * CATEGORY SERVICE - QUẢN LÝ DANH MỤC SẢN PHẨM
 * Nơi xử lý các Thể loại/Ngành hàng (Ví dụ: Đồ điện tử, Quần áo, Sách).
 */
@Service
@RequiredArgsConstructor
@Slf4j 
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    /**
     * Lấy toàn bộ danh mục không cần phân trang.
     * Vì số lượng danh mục thường rất ít (chỉ khoảng vài chục cái), ta có thể lấy ra toàn bộ List.
     */
    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CategoryResponse getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
        return categoryMapper.toResponse(category);
    }

    /**
     * TẠO MỚI DANH MỤC
     * @Transactional: Nếu trong quá trình tạo xảy ra lỗi kết nối DB, mọi thay đổi sẽ bị vứt bỏ.
     */
    @Transactional 
    public CategoryResponse create(CategoryRequest request) {
        log.info("Admin đang tạo danh mục mới: {}", request.getName());

        // LOGIC CHỐNG TRÙNG LẶP: Không cho phép tạo 2 danh mục trùng tên
        // Bạn không thể có 2 cái danh mục đều tên là "Đồ Điện Tử", sẽ gây nhầm lẫn cho người mua.
        if (categoryRepository.existsByName(request.getName())) {
            throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS);
        }

        Category category = categoryMapper.toEntity(request);
        category = categoryRepository.save(category);
        
        log.info("Tạo danh mục thành công. Mã danh mục: {}", category.getId());
        return categoryMapper.toResponse(category);
    }

    /**
     * CẬP NHẬT DANH MỤC
     */
    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        // LOGIC CHỐNG TRÙNG LẶP NÂNG CAO:
        // Khách có thể đổi tên danh mục, NHƯNG cái Tên Mới đó không được phép "Cướp tên" của một Danh mục khác đã tồn tại.
        // Chỉ khi tên thay đổi (khác tên cũ) ta mới cần vào DB để check xem tên mới có bị trùng không.
        if (!category.getName().equals(request.getName()) && categoryRepository.existsByName(request.getName())) {
            throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS);
        }

        // Cập nhật các trường dữ liệu từ DTO sang Entity
        categoryMapper.updateEntity(category, request); 
        category = categoryRepository.save(category);
        return categoryMapper.toResponse(category);
    }

    /**
     * XÓA MỀM DANH MỤC
     * Cũng giống như Product, ta không dùng lệnh DELETE SQL, mà dùng lệnh UPDATE active = false.
     * Để tránh các Hóa đơn hoặc Sản phẩm bị "Mồ côi" (Orphan) nếu bị mất Khóa Ngoại.
     */
    @Transactional
    public void delete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
        
        category.setActive(false);
        categoryRepository.save(category);
        log.info("Đã vô hiệu hóa danh mục id: {}", id);
    }
}
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated ProductService, CategoryService with extensive context comments.")
