# Hướng Dẫn Database & Flyway

## 1. JPA Auditing (Tự động ghi log Hệ thống)

### 1.1. Vấn đề thực tế (Why?)
Khi đi làm thực tế, ở bất kỳ bảng dữ liệu nào (như bảng `users`, `products`, `orders`), sếp hoặc khách hàng luôn yêu cầu bạn phải trả lời được 4 câu hỏi:
1. **Dòng dữ liệu này được tạo ra lúc nào?** (`created_at`)
2. **Ai là người đã tạo ra nó?** (`created_by`)
3. **Nó được sửa lần cuối vào lúc nào?** (`updated_at`)
4. **Ai là người sửa nó lần cuối cùng?** (`updated_by`)

Nếu làm theo cách "nông dân" (Thủ công): Ở mỗi file Service (ví dụ `CategoryService.java`), trước khi gọi hàm `save()`, bạn phải tự code:
```java
category.setCreatedAt(LocalDateTime.now());
category.setCreatedBy(userDangDangNhap);
// ... Lặp lại đoạn code này cho hàng chục class khác nhau! Cực kỳ mệt mỏi và dễ quên.
```

### 1.2. Giải pháp: Phép thuật của JPA Auditing
Spring Boot cung cấp **JPA Auditing** để làm việc này **hoàn toàn tự động**. Cứ mỗi khi bạn lưu (Insert) hoặc sửa (Update) bất kỳ cái gì xuống Database, Spring sẽ ngầm tự động điền 4 thông tin trên cho bạn.

Để sử dụng phép thuật này, dự án đã thiết lập 3 bước cực kỳ chuẩn chỉ:

**Bước 1: Tạo ra một "Ông nội" chung (`BaseAuditEntity.java`)**
Bạn có thể mở file `com.learning.common.entity.BaseAuditEntity.java` lên xem. Đây là một Class chứa sẵn 4 trường (field) cần thiết, được đánh các Annotation đặc biệt:
- `@CreatedDate`: Tự động điền ngày giờ hiện tại khi Insert.
- `@LastModifiedDate`: Tự động điền ngày giờ hiện tại khi Update.
- `@CreatedBy`: Tự động điền tên người tạo khi Insert.
- `@LastModifiedBy`: Tự động điền tên người sửa khi Update.

**Bước 2: Cho các "Cháu" kế thừa (Extends)**
Thay vì class nào cũng phải khai báo lại 4 trường trên, giờ đây `Category.java`, `Product.java`, `Order.java` chỉ cần viết thêm chữ `extends BaseAuditEntity`. Ngay lập tức, chúng được thừa hưởng toàn bộ siêu năng lực ghi log tự động.

**Bước 3: Chỉ cho Spring biết "Ai đang đăng nhập?" (`AuditConfig.java`)**
Ngày giờ thì máy tính tự lấy được, nhưng làm sao Spring biết "Ai" đang là người tạo/sửa để điền vào `@CreatedBy`?
Hãy mở file `com.learning.config.AuditConfig.java`. File này đóng vai trò như một tên "Chỉ điểm". Nó lục lọi trong `SecurityContextHolder` (nơi lưu trữ thông tin Đăng nhập bằng JWT) để bóc ra cái Email của người dùng hiện tại, rồi đưa cho JPA Auditing để ghi xuống Database.

🌟 **Kết quả:** Code của bạn ở các Service trở nên cực kỳ sạch sẽ. Bạn cứ vô tư gọi `repository.save()`, mọi thủ tục hành chính liên quan đến ngày tháng và người sửa đã có JPA Auditing lo hết dưới gầm xe!

## 2. Flyway (Công cụ Quản lý phiên bản Database)

### 2.1. Vấn đề thực tế (Why?)
Khi bạn code một mình, việc mở PgAdmin lên rồi click chuột tạo bảng `users`, tạo bảng `products` rất dễ dàng. 
Nhưng khi đi làm thực tế trong 1 Team có 10 người, vấn đề thảm họa sẽ xảy ra:
- Bạn vừa tạo thêm bảng `orders` ở máy bạn, làm sao 9 người kia cũng có bảng `orders` giống hệt bạn để chạy code? 
- Không lẽ bạn bảo họ: *"Ê, mở PgAdmin lên tạo bảng orders đi, nhớ thêm 3 cột id, total, status nhé"*? Họ gõ sai 1 chữ là code sập toàn tập!
- Khi dự án đẩy lên Server thật (Production), ai sẽ là người vào Server để tạo bảng? Rất nguy hiểm nếu làm thủ công.

### 2.2. Giải pháp: Flyway - "Git" dành cho Database
Để giải quyết bài toán trên, người ta dùng **Flyway**. Flyway hoạt động giống hệt như Git (lưu lại lịch sử thay đổi), nhưng là dành cho Database.

Thay vì tạo bảng bằng chuột, bạn bắt buộc phải viết câu lệnh SQL tạo bảng ra một file text, và lưu file đó chung với code Java. Bất cứ ai tải code Java về chạy, Flyway sẽ tự động đọc file SQL đó và chạy lệnh tạo bảng giùm họ. **Đảm bảo 100% mọi máy dev và Server đều có cấu trúc Database giống hệt nhau.**

### 2.3. Quy tắc của Flyway trong dự án này
**1. Vị trí đặt file:**
Tất cả các file kịch bản SQL đều phải nằm ở: `src/main/resources/db/migration/`

**2. Quy tắc đặt tên (BẮT BUỘC PHẢI CHUẨN KỂ TỪ DẤU CHẤM DẤU PHẨY):**
Format bắt buộc: `V<Version>__<Tên_Mô_Tả>.sql`
- Chữ `V` viết hoa.
- Kế tiếp là số Version (Ví dụ: `1`, `2`, `3` hoặc `1.1`).
- Bắt buộc phải có **2 DẤU GẠCH DƯỚI (`__`)**. Nhớ kỹ: 2 dấu gạch chứ không phải 1.
- Cuối cùng là tên mô tả (Ví dụ: `init`, `insert_data`).
- *Ví dụ chuẩn trong dự án:* `V1__init.sql` (Tạo cấu trúc bảng) và `V2__insert_data.sql` (Chèn dữ liệu mẫu).

**3. Cách Flyway hoạt động dưới gầm xe:**
- Lần đầu bạn chạy Spring Boot, Flyway sẽ tự động chạy file `V1`, sau đó chạy file `V2`. 
- Nó sẽ ngầm tạo ra một bảng đặc biệt tên là `flyway_schema_history` trong Database để đánh dấu: *"À, tôi đã chạy V1 và V2 rồi nhé"*.
- Lần sau bạn chạy lại Spring Boot, nó nhìn vào bảng history đó thấy V1 V2 đã chạy rồi, nó sẽ lờ đi không chạy lại nữa (nếu chạy lại lệnh CREATE TABLE sẽ bị lỗi ngay).
- **LƯU Ý CỰC KỲ QUAN TRỌNG KHI ĐI LÀM:** Một khi file `V1__init.sql` đã được chạy và commit lên Git, **bạn TUYỆT ĐỐI KHÔNG ĐƯỢC PHÉP mở file đó ra để sửa lại**. Nếu bạn lén sửa chữ bên trong, Flyway phát hiện file bị thay đổi (sai mã checksum) nó sẽ văng lỗi đỏ lòm và sập server ngay! 
- Nếu muốn thêm 1 cột mới vào bảng `users`, bạn phải tạo ra file mới `V3__add_column_phone.sql` chứa lệnh `ALTER TABLE...`. Đó chính là cách quản lý lịch sử (Version Control) của Database!
