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
