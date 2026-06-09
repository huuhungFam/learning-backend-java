package com.learning.common.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Class nền tảng (Base class). Bất kỳ Entity nào (Product, Category...) kế thừa class này
 * đều sẽ tự động có 4 cột theo dõi mà không cần tự tay viết lại ở từng file.
 * 
 * @MappedSuperclass báo cho JPA biết đây không phải 1 bảng độc lập, mà là class cha để kế thừa thuộc tính.
 * @EntityListeners(AuditingEntityListener.class) kích hoạt cơ chế tự động theo dõi (Audit) của JPA.
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseAuditEntity {

    @CreatedDate // JPA sẽ tự gán thời điểm tạo khi insert
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate // JPA sẽ tự cập nhật thời điểm khi update
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @CreatedBy // JPA sẽ gọi hàm auditorProvider() trong AuditConfig để lấy ra tên người tạo
    @Column(name = "created_by", updatable = false)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "updated_by")
    private String updatedBy;
}
