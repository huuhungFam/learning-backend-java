package com.learning.category;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * [TẦNG REPOSITORY - HỘP ĐEN GIAO TIẾP VỚI DATABASE]
 * 
 * Câu hỏi thường gặp: "Tại sao không thấy dòng lệnh SQL (SELECT, INSERT) nào ở đây?"
 * Trả lời: Đây là phép thuật của Spring Data JPA.
 * - Bằng việc extends `JpaRepository<Category, Long>`, cái interface này tự động được thừa hưởng sẵn 
 *   hàng chục hàm xịn sò như `findAll()`, `findById()`, `save()`, `deleteById()`... 
 *   Spring sẽ TỰ ĐỘNG lén tạo ra code SQL tương ứng dưới gầm xe để chọc vào Database.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    /**
     * TÍNH NĂNG "ĐẶT TÊN HÀM SINH RA SQL" (Query Creation)
     * - Khi Spring đọc thấy chữ `exists`: Nó tự động biết bạn muốn gõ lệnh `SELECT COUNT(*) > 0`.
     * - Chữ `By`: Báo hiệu bắt đầu điều kiện WHERE.
     * - Chữ `Name`: Báo hiệu sẽ tìm theo cột `name`.
     * => Dịch ra SQL thật: "SELECT COUNT(*) > 0 FROM categories WHERE name = ?"
     * Lập trình viên không cần viết một dòng SQL nào, chỉ cần đặt tên hàm chuẩn quy tắc!
     */
    boolean existsByName(String name);
}
