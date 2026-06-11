package com.learning.category;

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
