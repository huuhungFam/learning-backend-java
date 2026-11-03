package com.learning.category;

import com.learning.common.entity.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * [TẦNG ENTITY - BẢN ĐỒ KẾT NỐI DATABASE]
 * Lớp này đại diện cho bảng 'categories' dưới cơ sở dữ liệu.
 *
 * @Entity: Báo cho Spring (Hibernate) biết class này là một bảng trong Database.
 * @Table: Chỉ định rõ tên bảng dưới DB là "categories" (nếu không có, nó sẽ lấy mặc định là "Category").
 *
 * Tại sao lại kế thừa BaseAuditEntity?
 * - Để được xài ké tự động 4 cột: created_at, created_by, updated_at, updated_by mà không cần code lại.
 */


/*
 * GHI NHỚ 1 - Vì sao Entity không dùng @Data trong project này?
 *
 * @Data là gói gồm @Getter, @Setter, @RequiredArgsConstructor, @ToString và
 * @EqualsAndHashCode. Nó tiện cho DTO, nhưng cần thận trọng với JPA Entity.
 *
 * Rủi ro A - @ToString và quan hệ hai chiều:
 * Order chứa List<OrderDetail>, còn OrderDetail lại trỏ về Order. Nếu cả hai
 * toString() đều in toàn bộ quan hệ, chúng có thể gọi qua lại đến
 * StackOverflowError. LAZY relation cũng có thể bị tải ngoài ý muốn khi log.
 *
 * Rủi ro B - @EqualsAndHashCode dựa trên mọi field:
 * ID của Entity thường chỉ có sau khi insert, còn relation có thể là Hibernate
 * proxy. Dùng tất cả field để so sánh có thể làm kết quả equals/hashCode thay đổi
 * khi Entity đang nằm trong HashSet hoặc HashMap. Nếu thật sự cần equals/hashCode,
 * phải thiết kế theo identity của Entity và hiểu vòng đời transient/persisted.
 *
 * Quy tắc của project:
 * - DTO đơn thuần có thể dùng @Data.
 * - Entity dùng @Getter/@Setter và không tự động sinh toString/equals/hashCode.
 * Đây là lựa chọn an toàn cho project học tập, không phải lệnh cấm tuyệt đối ở
 * mọi công ty; một số dự án vẫn dùng Lombok với cấu hình exclude/include rõ ràng.
 */

/*
 * GHI NHỚ 2 - @AllArgsConstructor và @RequiredArgsConstructor
 *
 * @AllArgsConstructor tạo constructor nhận tất cả field được khai báo trực tiếp
 * trong class. Nó tiện trong test hoặc khi tạo object đầy đủ, nhưng constructor
 * Entity quá dài sẽ khó đọc khi số field tăng.
 *
 * @RequiredArgsConstructor chỉ lấy field final hoặc field có @NonNull. Ví dụ:
 *
 *   @RequiredArgsConstructor
 *   class UserService {
 *       private final UserRepository userRepository;
 *       private String displayName;
 *   }
 *
 * Lombok sinh constructor UserService(UserRepository userRepository), còn
 * displayName không nằm trong constructor. Đây là pattern phổ biến để constructor
 * injection trong Spring vì dependency bắt buộc được thể hiện bằng final.
 */
@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Category extends BaseAuditEntity {

    // @Id: Đánh dấu đây là Khóa chính (Primary Key).
    // @GeneratedValue(strategy = GenerationType.IDENTITY): Báo cho DB tự động tăng số ID lên (1, 2, 3...) mỗi khi thêm mới.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Column: Ràng buộc cột này.
    // nullable = false (Không được để trống)
    // unique = true (Tên danh mục không được trùng nhau)
    // length = 100 (Tối đa 100 ký tự)
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    // Cờ đánh dấu còn hoạt động hay không (Xóa mềm - Soft Delete)
    @Column(nullable = false)
    private boolean active = true;
}
