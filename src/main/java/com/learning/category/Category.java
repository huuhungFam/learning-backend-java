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
@Data là gói combo 5-trong-1 tự động sinh ra: @Getter, @Setter, @RequiredArgsConstructor, @ToString, và @EqualsAndHashCode.
Tuy nhiên, trong dự án này (và ở tất cả các công ty thực tế), người ta TUYỆT ĐỐI CẤM dùng @Data cho các
file Entity (Tầng tương tác với Database). Thay vào đó, phải gõ lóc cóc @Getter và @Setter.

Lý do là vì 2 quả bom nổ chậm sau đây do @Data ngầm sinh ra:
1. Quả bom thứ nhất: Vòng lặp vô tận (StackOverflowError) do @ToString
Hãy tưởng tượng bạn có 2 Entity là Order (Đơn hàng) và OrderDetail (Chi tiết Đơn hàng) trỏ qua trỏ lại nhau (Quan hệ 2 chiều).
    1 Order chứa 1 danh sách các OrderDetail.
    1 OrderDetail lại trỏ ngược về cha của nó là Order.
Nếu bạn dùng @Data, nó sẽ tự sinh ra hàm toString() in ra toàn bộ dữ liệu.
Khi in Order, nó bảo: "Để tao chạy đi in các thằng con OrderDetail đã".
Lúc in OrderDetail, nó lại bảo: "Để tao chạy về in thằng cha Order của tao đã".
Kết quả: Chúng nó gọi nhau qua lại đến vô tận, tạo ra một vòng lặp chết chóc khiến RAM của server nổ tung,
quăng ra lỗi StackOverflowError và sập luôn ứng dụng!

2. Quả bom thứ hai: Lỗi so sánh dữ liệu do @EqualsAndHashCode
Khi bạn dùng @Data, nó ngầm sinh ra hàm equals() và hashCode() so sánh dựa trên TẤT CẢ các trường trong class.
Trong JPA (Hibernate), dữ liệu thường được load kiểu lười biếng (LAZY) hoặc sinh tự động (ID tự tăng). Việc so sánh
dựa trên tất cả các trường sẽ làm Hibernate bị "ngáo", sinh ra những hành vi cực kỳ khó đoán, ví dụ như tự nhiên dữ liệu
biến mất khi nhét vào một cái danh sách kiểu Set<>. Chuẩn mực đi làm là hàm equals() của Entity chỉ được phép so sánh
duy nhất trường ID mà thôi.

Vậy tóm lại quy tắc đi làm là gì?
    -Đối với các file DTO (OrderRequest, OrderResponse...): Vì chúng chỉ là những cái "rổ nhựa" đựng dữ liệu đơn thuần,
không móc nối vòng vèo với Database, nên bạn THOẢI MÁI dùng @Data cho code ngắn gọn.
    -Đối với các file Entity (Order.java, Product.java...): TẤT YẾU phải dùng @Getter, @Setter tách rời. Cấm tuyệt đối @Data,
@ToString hay @EqualsAndHashCode.
*/


/*
### 1. `@AllArgsConstructor` (Tạo Constructor cho TẤT CẢ các biến)
Toàn bộ các biến có trong Class của bạn (bất kể là biến thường hay biến `final`) và gom lại tạo thành một cái
Constructor siêu to khổng lồ.
👉 **Dùng khi nào?** Thường dùng ở các file **Entity** hoặc **DTO**, khi bạn muốn dễ dàng tạo nhanh một đối tượng và
truyền vào cục dữ liệu khổng lồ cùng một lúc.


### 2. `@RequiredArgsConstructor` (Tạo Constructor ĐẶC BIỆT)

Thằng này kén chọn hơn rất nhiều. Nó KHÔNG lấy tất cả. Nó **chỉ tạo Constructor cho những biến nào BẮT BUỘC phải có (Required)**.
Vậy trong Java, biến nào là biến "Bắt buộc"? Đó là những biến có chữ final (hoặc được gắn mác `@NonNull`).
Bất cứ biến nào không có chữ `final`, nó lờ đi luôn.

**Ví dụ:**
```java
@RequiredArgsConstructor
public class User {
    private Long id;             // Biến thường (Bỏ qua)
    private String username;     // Biến thường (Bỏ qua)
    private final String role;   // Có chữ final (Lụm!)
}
```
Lombok sẽ sinh ra đoạn code:
```java
// Chỉ tạo Constructor cho biến final
public User(String role) {
    this.role = role;
}
```

👉 **Dùng khi nào?** Đây là **Tiêu chuẩn công nghiệp (Best Practice) trong Spring Boot** dùng để Tiêm Phụ Thuộc
(Dependency Injection).

* */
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
