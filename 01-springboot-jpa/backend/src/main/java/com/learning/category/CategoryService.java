package com.learning.category;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * CATEGORY SERVICE - QUẢN LÝ DANH MỤC SẢN PHẨM
 * Nơi xử lý các Thể loại/Ngành hàng (Ví dụ: Đồ điện tử, Quần áo, Sách).
 */
@Service
@RequiredArgsConstructor
@Slf4j // Sinh ra đối tượng 'log' để in các thông báo ra console (phục vụ cho việc debug sau này)
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    /**
     * Lấy toàn bộ danh mục không cần phân trang.
     * Vì số lượng danh mục thường rất ít (chỉ khoảng vài chục cái), ta có thể lấy ra toàn bộ List.
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAll() {
        return categoryRepository.findAllByActiveTrueOrderByNameAsc().stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoryResponse getById(Long id) {
        Category category = categoryRepository.findByIdAndActiveTrue(id)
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

    /*
     * BA CÁCH CẬP NHẬT ENTITY - đọc theo thứ tự: cơ chế -> ưu điểm -> rủi ro.
     *
     * Cách 1 - Setter thủ công
     *   Category category = repository.findById(id).orElseThrow(...);
     *   category.setName(request.getName());
     *   category.setDescription(request.getDescription());
     *
     * Dễ kiểm soát chính xác field nào được sửa và rất phù hợp khi chỉ đổi một,
     * hai field như status. Nhược điểm là lặp code khi DTO có nhiều field.
     *
     * Cách 2 - MapStruct với @MappingTarget (project đang dùng)
     *   void updateEntity(@MappingTarget Category entity, CategoryRequest request);
     *   categoryMapper.updateEntity(category, request);
     *
     * MapStruct sinh code setter lúc compile, không dùng reflection lúc runtime.
     * Service ngắn hơn và lỗi lệch kiểu có thể được phát hiện khi build. Đổi lại,
     * phải cấu hình annotation processor và khai báo ignore/map rõ cho field nhạy
     * cảm như id, active, relation và audit field. MapStruct là lựa chọn phổ biến,
     * nhưng không phải lựa chọn bắt buộc cho mọi project.
     *
     * Cách 3 - BeanUtils.copyProperties
     *   BeanUtils.copyProperties(request, category, "id", "createdAt", "createdBy");
     *
     * Dùng nhanh và không cần thư viện mới, nhưng reflection làm lỗi mapping khó
     * thấy ở compile time. Nếu quên exclude field cấm sửa, dữ liệu cũ có thể bị
     * ghi đè bằng null. Vì vậy cách này cần kiểm soát kỹ khi model lớn.
     *
     * Cách chọn:
     * - Một vài field hoặc nghiệp vụ đặc biệt: setter thủ công thường rõ nhất.
     * - PUT cập nhật nhiều field có cấu trúc ổn định: MapStruct giúp giảm lặp.
     * - PATCH cần DTO riêng và NullValuePropertyMappingStrategy.IGNORE để field
     *   null mang nghĩa "không cập nhật", thay vì vô tình xóa dữ liệu cũ.
     */
    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {
        // A: Entity đang được Hibernate quản lý, chứa dữ liệu cũ từ DB.
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        // LOGIC CHỐNG TRÙNG LẶP NÂNG CAO:
        // Khách có thể đổi tên danh mục, NHƯNG cái Tên Mới đó không được phép "Cướp tên" của một Danh mục khác đã tồn tại.
        // Chỉ khi tên thay đổi (khác tên cũ) ta mới cần vào DB để check xem tên mới có bị trùng không.
        if (!category.getName().equals(request.getName()) && categoryRepository.existsByName(request.getName())) {
            throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS);
        }

        // Cập nhật các trường dữ liệu từ DTO sang Entity
        // B: MapStruct gán các field cho phép sửa vào chính Entity cũ.
        categoryMapper.updateEntity(category, request);
        // C: save trả về Entity sau khi đồng bộ; trong transaction, dirty checking
        // cũng có thể tự phát UPDATE dù không gọi save rõ ràng.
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
