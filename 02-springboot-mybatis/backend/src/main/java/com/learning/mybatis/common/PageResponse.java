// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.common;

// List: Danh sách có thứ tự.
import java.util.List;

// Generic <T> giúp một cấu trúc phân trang dùng cho nhiều kiểu response.
public class PageResponse<T> { // Khai báo class PageResponse; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final List<T> content; // Chỉ các phần tử của trang hiện tại, không tải cả bảng.
    private final int page; // API dùng số trang bắt đầu từ 1.
    private final int size; // Số phần tử tối đa của một trang.
    private final long totalElements; // Kết quả COUNT với đúng cùng bộ lọc của query lấy content.
    private final long totalPages; // Tổng số trang, bằng 0 nếu không có dữ liệu.
    // Constructor tập hợp nội dung và metadata sau khi service đã chạy query và COUNT.
    public PageResponse(List<T> content, int page, int size, long totalElements) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.content = List.copyOf(content); // Copy để bên ngoài không sửa cấu trúc list đã trả.
        this.page = page; // Giữ nguyên quy ước trang 1-based của API.
        this.size = size; // Size đã được controller giới hạn từ 1 đến 100.
        this.totalElements = totalElements; // COUNT trả long vì bảng có thể lớn.
        this.totalPages = totalElements / size + (totalElements % size == 0 ? 0 : 1); // Chia làm tròn lên, không dùng double.
    } // Kết thúc constructor.
    public List<T> getContent() { return content; } // Jackson dùng getter để sinh JSON content.
    public int getPage() { return page; } // Trả số trang hiện tại.
    public int getSize() { return size; } // Trả giới hạn số dòng.
    public long getTotalElements() { return totalElements; } // Trả tổng số dòng phù hợp bộ lọc.
    public long getTotalPages() { return totalPages; } // Trả tổng số trang cho frontend.
} // Kết thúc DTO dùng chung.

