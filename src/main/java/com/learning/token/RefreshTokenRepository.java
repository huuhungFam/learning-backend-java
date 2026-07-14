package com.learning.token;

import com.learning.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
/**
 Hai khái niệm này cực kỳ hay và là những viên gạch nền tảng rất quan trọng trong Java hiện đại! Mình sẽ giải phẫu từng cái một:

 ### 1. `Optional` là gì? (Phát minh vĩ đại của Java 8)

 Trong lịch sử lập trình, có một lỗi được mệnh danh là **"Sai lầm tỷ đô" (The Billion Dollar Mistake)**.
 Đó chính là lỗi `NullPointerException` (Lỗi do xài một biến rỗng).

 Giả sử hàm của bạn trả về thẳng chữ `RefreshToken` thay vì `Optional`:
             ```java
             RefreshToken findByToken(String token);
             ```
 Nếu tìm thấy token dưới Database, nó sẽ trả về cục dữ liệu. Nếu **không tìm thấy**, nó sẽ trả về một cái hố đen hư vô mang tên `null`.
 Một anh Dev gà mờ gọi hàm này, không thèm kiểm tra xem nó có rỗng hay không mà vội vàng chấm lấy ID:
             ```java
             RefreshToken r = repository.findByToken("abc");
             System.out.println(r.getId()); // BÙM! Lỗi NullPointerException văng tung tóe làm sập Server.
             ```

 **Sự xuất hiện của chiếc hộp `Optional`:**
 Để ngăn chặn các Dev gà mờ làm sập Server, Java chế ra một **Chiếc hộp an toàn** tên là `Optional`.
 Hàm `findByToken` lúc này không ném trực tiếp cục dữ liệu ra nữa, mà nó sẽ bỏ cục dữ liệu vào chiếc hộp `Optional` rồi đưa chiếc hộp cho bạn.

 Dù có tìm thấy hay không, **chiếc hộp không bao giờ bị `null`**.
 - Nếu tìm thấy: Chiếc hộp chứa token bên trong.
 - Nếu không tìm thấy: Chiếc hộp **Rỗng (Empty)**.

 Bạn cầm chiếc hộp, bạn bắt buộc phải dùng các lệnh khui hộp an toàn thì mới lấy được đồ. Lệnh phổ biến nhất mà bạn hay thấy trong dự án này chính là:
             ```java
             RefreshToken r = repository.findByToken("abc")
             .orElseThrow(() -> new AppException(ErrorCode.TOKEN_NOT_FOUND));
             ```
 Lệnh `orElseThrow` có nghĩa là: *"Hãy mở hộp ra cho tôi. NẾU CÓ ĐỒ thì lấy ra xài. CÒN NẾU HỘP RỖNG thì ngay lập tức
 ném ra 1 cái AppException đập thẳng vào mặt thằng Frontend"*. Code của bạn vĩnh viễn không bao giờ bị dính lỗi `NullPointerException` nữa!

 ---

 ### 2. `@Param("user")` là gì?

 Bạn hãy nhìn lên dòng `@Query` nằm ngay trên đầu hàm đó:
 ```java
 @Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user")
 ```
 Bạn thấy chữ **`:user`** ở trong ngoặc kép không? Nó là một cái **"lỗ hổng chờ điền từ"** (Placeholder). Lệnh SQL này
 đang dịch nôm na là: *"Cập nhật hủy tất cả token của cái thằng user CÓ TÊN LÀ :user"*.

 Thế làm sao Spring Boot biết lấy cái giá trị nào ở ngoài thế giới Java để đắp vào cái lỗ hổng `:user` trong câu lệnh SQL kia?

 Đó là lúc **`@Param("user")`** xuất hiện ở tham số của hàm:
 ```java
 void revokeAllUserTokens(@Param("user") User user)
 ```
 Dòng này ra lệnh cho Spring Boot: *"Này bà quản gia, hãy lấy cái cục dữ liệu `User` do tao vừa truyền vào, đem nhét nó
 vào cái lỗ hổng mang tên `:user` ở trên cái câu lệnh SQL kia nhé!"*.

  **Tại sao phải gắn @Param mà không để nó tự hiểu?**
 Bởi vì khi Java Build (Biên dịch) ra mã máy thuật toán, cái chữ `User user` của bạn thường bị máy tính biến đổi thành
 một cái chữ loằng ngoằng nào đó để tối ưu hóa. Nếu không có cái nhãn dán `@Param("user")` chỉ điểm một cách tường minh,
 Spring Boot sẽ bị mất phương hướng và không biết nhét cục dữ liệu nào vào cái lỗ hổng `:user` kia!
 */

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);

    // Hủy bỏ (Revoke) toàn bộ token cũ của User khi tạo token mới hoặc khi đăng xuất
    @Modifying // Đánh dấu đây là hàm làm thay đổi dữ liệu (Update/Delete)
    @Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user")
    void revokeAllUserTokens(@Param("user") User user);
}
