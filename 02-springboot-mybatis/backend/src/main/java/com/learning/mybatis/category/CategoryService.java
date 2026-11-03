// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.category;

// PageResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.common.PageResponse;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// Service: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Service;
// Transactional: Mở/ghép transaction qua proxy Spring.
import org.springframework.transaction.annotation.Transactional;
// ResponseStatusException: Lỗi nghiệp vụ mang HTTP status.
import org.springframework.web.server.ResponseStatusException;

@Service // Spring tạo bean chứa nghiệp vụ Category.
public class CategoryService { // Khai báo class CategoryService; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final CategoryMapper categoryMapper; // Dependency không bị thay sau constructor.
    public CategoryService(CategoryMapper categoryMapper) { // Nhận dependency/cấu hình và gán vào field để object sẵn sàng hoạt động.
        this.categoryMapper = categoryMapper; // Một constructor duy nhất đủ để Spring inject, không cần Lombok hay @Autowired.
    } // Kết thúc constructor.
    @Transactional(readOnly = true) // Gom query content/COUNT trong use case đọc.
    public PageResponse<CategoryResponse> list(String keyword, int page, int size) { // Đọc trang và COUNT cùng bộ lọc.
        String text = keyword.trim(); // Dùng cùng keyword cho query và COUNT.
        long offset = (long) (page - 1) * size; // Page API bắt đầu từ 1 nhưng OFFSET bắt đầu từ 0.
        var rows = categoryMapper.findActive(text, size, offset); // SQL giới hạn số dòng tại DB.
        var content = rows.stream().map(this::toResponse).toList(); // Mapping từng row sang DTO.
        return new PageResponse<>(content, page, size, categoryMapper.count(text)); // Trả dữ liệu và metadata, không đoán total từ size.
    } // Kết thúc list.
    @Transactional(readOnly = true) // Query đọc một bản ghi.
    public CategoryResponse getById(Long id) { return toResponse(findActive(id)); } // Inactive được coi là không có trong catalog.
    @Transactional // Unique constraint lỗi thì transaction rollback.
    public CategoryResponse create(CategoryRequest request) { // Tạo tài nguyên theo nghiệp vụ.
        Category category = new Category(); // Object chưa có ID.
        applyRequest(category, request); // Copy các field hợp lệ từ DTO input.
        category.setActive(true); // Mặc định danh mục mới được dùng.
        categoryMapper.insert(category); // INSERT thật và nhận ID sinh bởi database.
        return toResponse(category); // Mapping output bằng constructor thủ công.
    } // Kết thúc create.
    @Transactional // Toàn bộ đọc/kiểm tra/update là một use case.
    public CategoryResponse update(Long id, CategoryRequest request) { // Cập nhật bằng SQL tường minh.
        Category category = findActive(id); // ID thiếu/inactive trả 404.
        applyRequest(category, request); // Đổi field mới chỉ sửa object trong bộ nhớ.
        if (categoryMapper.update(category) != 1) { throw notFound(); } // SQL UPDATE mới lưu thay đổi; 0 dòng là không còn bản ghi active.
        return toResponse(category); // Trả dữ liệu đã ghi thành công.
    } // Kết thúc update.
    @Transactional // Soft delete được commit khi method hoàn tất.
    public void delete(Long id) { // Soft delete, giữ lịch sử/FK.
        if (categoryMapper.deactivate(id) != 1) { throw notFound(); } // Giữ dữ liệu để products và lịch sử còn FK.
    } // Kết thúc delete.
    private Category findActive(Long id) { // Tìm Category theo ID, chỉ nhận bản ghi active.
        return categoryMapper.findById(id).filter(Category::isActive).orElseThrow(this::notFound); // Optional rỗng hoặc inactive cùng trả 404.
    } // Kết thúc findActive.
    private ResponseStatusException notFound() { return new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy danh mục"); } // Lỗi chủ động có HTTP status.
    private void applyRequest(Category category, CategoryRequest request) { // Copy input hợp lệ vào model trong RAM.
        category.setName(request.getName().trim()); // Tên không giữ khoảng trắng thừa ngoài cùng.
        category.setDescription(request.getDescription() == null ? null : request.getDescription().trim()); // Không gọi trim trên null.
    } // Kết thúc mapping input.
    private CategoryResponse toResponse(Category category) { // Mapping model thành DTO bằng constructor.
        return new CategoryResponse(category.getId(), category.getName(), category.getDescription()); // Chỉ công bố những field API cần.
    } // Kết thúc mapping output.
} // Kết thúc CategoryService.

