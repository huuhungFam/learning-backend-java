package com.learning.product;

import com.learning.category.Category;
import com.learning.category.CategoryRepository;
import com.learning.common.dto.PageResponse;
import com.learning.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    // Lấy toàn bộ sản phẩm (Có Phân Trang - Rất quan trọng khi DB có hàng triệu SP)
    public PageResponse<ProductResponse> getAll(int page, int size, String sortDir, String sortField) {
        // Cấu hình Sắp xếp (ASC hay DESC)
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        
        // Chú ý: page trên API thường truyền vào là 1, nhưng Spring Data JPA đếm page từ 0
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        Page<Product> productPage = productRepository.findAll(pageable);
        
        // Dùng class PageResponse của chúng ta đã viết để bọc dữ liệu lại
        return PageResponse.of(productPage.map(productMapper::toResponse));
    }

    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id: " + id));
        return productMapper.toResponse(product);
    }

    @Transactional
    public ProductResponse create(ProductRequest request) {
        log.info("Bắt đầu tạo sản phẩm: {}", request.getName());
        
        // Kiểm tra xem ID Danh mục người dùng gửi lên có thật sự tồn tại không
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục với id: " + request.getCategoryId()));

        Product product = productMapper.toEntity(request);
        product.setCategory(category); // Lắp thẻ Category vào Sản phẩm
        
        product = productRepository.save(product);
        log.info("Tạo sản phẩm thành công với id: {}", product.getId());
        return productMapper.toResponse(product);
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id: " + id));

        // Nếu người dùng đòi đổi Category
        if (!product.getCategory().getId().equals(request.getCategoryId())) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục với id: " + request.getCategoryId()));
            product.setCategory(category);
        }

        productMapper.updateEntity(product, request);
        product = productRepository.save(product);
        return productMapper.toResponse(product);
    }

    @Transactional
    public void delete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id: " + id));
        // Xóa mềm
        product.setActive(false);
        productRepository.save(product);
        log.info("Đã vô hiệu hóa sản phẩm id: {}", id);
    }
}
