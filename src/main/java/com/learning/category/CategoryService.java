package com.learning.category;

import com.learning.exception.BadRequestException;
import com.learning.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service xử lý logic nghiệp vụ liên quan đến Danh mục.
 */
@Service
@RequiredArgsConstructor
@Slf4j // Tự động tạo Logger
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CategoryResponse getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục với id: " + id));
        return categoryMapper.toResponse(category);
    }

    @Transactional // Nếu Insert bị lỗi sẽ tự động Rollback lại
    public CategoryResponse create(CategoryRequest request) {
        log.info("Bắt đầu tạo danh mục mới: {}", request.getName());

        if (categoryRepository.existsByName(request.getName())) {
            throw new BadRequestException("Tên danh mục đã tồn tại");
        }

        Category category = categoryMapper.toEntity(request);
        category = categoryRepository.save(category);
        
        log.info("Tạo danh mục thành công với id: {}", category.getId());
        return categoryMapper.toResponse(category);
    }

    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục với id: " + id));

        // Nếu user đổi tên danh mục, cần check xem tên mới có trùng với đứa khác không
        if (!category.getName().equals(request.getName()) && categoryRepository.existsByName(request.getName())) {
            throw new BadRequestException("Tên danh mục đã tồn tại");
        }

        categoryMapper.updateEntity(category, request); // Cập nhật đè dữ liệu mới vào
        category = categoryRepository.save(category);
        return categoryMapper.toResponse(category);
    }

    @Transactional
    public void delete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục với id: " + id));
        
        // Thay vì xóa cứng (DELETE) khỏi DB, ta dùng Xóa Mềm (Soft Delete) bằng cách set active = false.
        // Điều này giúp giữ lại lịch sử các Đơn hàng đã lỡ mua sản phẩm thuộc danh mục này.
        category.setActive(false);
        categoryRepository.save(category);
        log.info("Đã vô hiệu hóa danh mục id: {}", id);
    }
}
