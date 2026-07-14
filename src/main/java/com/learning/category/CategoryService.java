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
@Slf4j // Sinh ra đối tượng 'log' để in các thông báo ra console (phục vụ cho việc debug sau này)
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

    /*
    * Trong Spring Boot và Java nói chung, khi làm việc với Database (JPA/Hibernate), có 3 cách phổ biến nhấtđể cập nhật
      (Update) một đối tượng. Mỗi cách sẽ có ưu/nhược điểm riêng:
### Cách 1: Gán tay thủ công (Manual Setter) - Cách truyền thống nhất
Đây là cách cơ bản nhất mà ai mới học cũng dùng. Quy trình là: Lấy Entity từ DB lên -> Gán từng trường mới vào -> Lưu lại.

            ```java
            public CategoryResponse update(Long id, CategoryRequest request) {
                Category category = categoryRepository.findById(id).orElseThrow(...);

                // Gán tay từng trường một
                category.setName(request.getName());
                category.setDescription(request.getDescription());
                category.setActive(request.isActive());

                // Lưu xuống DB
                categoryRepository.save(category);
                return ...;
            }
            ```
- Ưu điểm: Cực kỳ an toàn, mình kiểm soát được 100% việc trường nào được phép đổi, trường nào không.
- Nhược điểm: Cực hình! Hãy tưởng tượng bảng `Product` hay `User` có tới 50 cột, bạn sẽ phải gõ lóc cóc 50 dòng
`set` lặp đi lặp lại rất mỏi tay và làm file code dài dằng dặc.

### Cách 2: Dùng thư viện MapStruct (CÁCH DỰ ÁN NÀY ĐANG DÙNG)
Thay vì code tay, ta mượn "phép thuật" của thư viện MapStruct để nó tự động gán dữ liệu đè lên Entity giúp mình.
Trong `CategoryMapper.java`, ta định nghĩa 1 hàm có chữ `@MappingTarget`:
            ```java
            // Đắp đè dữ liệu từ `request` vào cái `entity` cũ có sẵn
            void updateEntityFromRequest(CategoryRequest request, @MappingTarget Category entity);
            ```

Và ở `CategoryService`, code sẽ thu ngắn lại chỉ còn 1 dòng thần thánh:
            ```java
            public CategoryResponse update(Long id, CategoryRequest request) {
                Category category = categoryRepository.findById(id).orElseThrow(...);

                // Chỉ 1 dòng duy nhất! MapStruct tự lo việc set đè 50 cái trường.
                categoryMapper.updateEntityFromRequest(request, category);

                categoryRepository.save(category);
                return ...;
            }
            ```
- **Ưu điểm:** Code ở Service cực kỳ "sạch" và ngắn gọn. Chạy rất nhanh (do nó tự sinh code `set` ở dưới gầm xe chứ
không dùng Reflection như cách 3). Đây là **Tiêu chuẩn công nghiệp (Best Practice)** hiện nay.
- **Nhược điểm:** Phải cài đặt thư viện MapStruct ban đầu.

### Cách 3: Dùng `BeanUtils.copyProperties` (Ăn sẵn của Spring Boot)
Spring cung cấp sẵn một công cụ copy dữ liệu từ class này sang class khác cực nhanh.

            ```java
            public CategoryResponse update(Long id, CategoryRequest request) {
                Category category = categoryRepository.findById(id).orElseThrow(...);

                // Copy tất cả mọi thứ từ request đè sang category
                // (Bỏ qua việc copy đè ID và Ngày tạo vì đó là những trường cấm sửa)
                BeanUtils.copyProperties(request, category, "id", "createdAt", "createdBy");

                categoryRepository.save(category);
                return ...;
            }
            ```
- **Ưu điểm:** Dùng được ngay lập tức, không cần cài thêm thư viện gì cả.
- **Nhược điểm:**
  1. Dễ gây "tai nạn": Nếu quên liệt kê các trường cấm sửa (`"id"`, `"createdAt"`) vào cuối hàm, nó sẽ copy đè luôn
thành `null` làm hỏng Database.
  2. Hiệu năng kém: Nó dùng kỹ thuật *Reflection* để quét ngầm các biến, nên chạy chậm hơn MapStruct khá nhiều.
Đi làm thực tế các dự án lớn rất hạn chế xài thằng này.

---

**Tóm lại:**
- Nếu bạn chỉ cập nhật **1-2 trường nhỏ** (Ví dụ như hàm Đổi trạng thái Đơn hàng, hay Mở khóa Tài khoản): Dùng **Cách 1
(Setter tay)** cho an toàn và nhanh gọn.
- Nếu bạn cập nhật **toàn bộ đối tượng** thông qua nút Edit trên giao diện: Bắt buộc nên học và dùng **Cách 2
(MapStruct)** để giữ cho code luôn gọn gàng và xịn sò!
    * */
    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {
        //category = A
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));

        // LOGIC CHỐNG TRÙNG LẶP NÂNG CAO:
        // Khách có thể đổi tên danh mục, NHƯNG cái Tên Mới đó không được phép "Cướp tên" của một Danh mục khác đã tồn tại.
        // Chỉ khi tên thay đổi (khác tên cũ) ta mới cần vào DB để check xem tên mới có bị trùng không.
        if (!category.getName().equals(request.getName()) && categoryRepository.existsByName(request.getName())) {
            throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS);
        }

        // Cập nhật các trường dữ liệu từ DTO sang Entity
        // category = B
        categoryMapper.updateEntity(category, request);
        // category = C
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
