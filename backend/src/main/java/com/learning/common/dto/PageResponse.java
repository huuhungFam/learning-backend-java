package com.learning.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Class bọc dữ liệu trả về cho các API có phân trang.
 * Thay vì trả về đối tượng Page của Spring Data JPA (có quá nhiều trường thừa),
 * ta dùng class này để lược bỏ bớt, chỉ giữ lại các thông tin cần thiết nhất cho Frontend.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> content;        // Danh sách dữ liệu của trang hiện tại
    private int page;               // Trang hiện tại (đã được +1 để dễ nhìn với user)
    private int size;               // Số phần tử trên 1 trang
    private long totalElements;     // Tổng số lượng phần tử trên toàn DB
    private int totalPages;         // Tổng số trang
    private boolean last;           // Cờ đánh dấu đây có phải trang cuối cùng không

    // Hàm tiện ích để chuyển đổi từ đối tượng Page của Spring sang PageResponse của mình
    public static <T> PageResponse<T> of(Page<T> page) {
        return PageResponse.<T>builder()
                .content(page.getContent())
                .page(page.getNumber() + 1) // Để client dễ hiểu, 1-based thay vì 0-based
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}
