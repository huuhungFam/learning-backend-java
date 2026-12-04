# Đối chiếu JPA sau khi đã học MyBatis

Học phần này ở ngày 20–22 theo kế hoạch 30 ngày, hoặc khi người học yêu cầu đổi nhịp. Dùng Java 21 trong backend JPA, tách với terminal Java 17.

## Mở đúng những file tương ứng

| Vấn đề | MyBatis | JPA |
| --- | --- | --- |
| Điểm bắt đầu | [CategoryService](../../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java) | [CategoryService](../../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryService.java) |
| Truy cập DB | [CategoryMapper.java](../../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryMapper.java) và [XML](../../../../02-springboot-mybatis/backend/src/main/resources/mapper/CategoryMapper.xml) | [CategoryRepository](../../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryRepository.java) |
| Model | [Category](../../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/Category.java) | [Category entity](../../../../01-springboot-jpa/backend/src/main/java/com/learning/category/Category.java) |
| JOIN và quan hệ | [ProductMapper.xml](../../../../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml) | [ProductRepository](../../../../01-springboot-jpa/backend/src/main/java/com/learning/product/ProductRepository.java) và [entity](../../../../01-springboot-jpa/backend/src/main/java/com/learning/product/Product.java) |
| Giao dịch | [OrderService](../../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java) | [OrderService](../../../../01-springboot-jpa/backend/src/main/java/com/learning/order/OrderService.java) |

Đọc code thực tế trước khi suy luận: tên module giống nhau không bảo đảm JSON, endpoint hoặc query parameter giống nhau.

## Khác biệt contract phải kiểm trước khi gọi API

Đối chiếu hai CategoryController hiện tại:

| Thao tác | MyBatis 8081 | JPA 8080 |
| --- | --- | --- |
| GET danh sách Category | Public, PageResponse có `content` và metadata | Cần CATEGORY_READ, ApiResponse chứa danh sách trong `data` |
| POST/PUT Category | CATALOG_WRITE | CATEGORY_WRITE |
| ID từ POST thành công | `response.id` | `response.data.id` |
| DELETE Category | 204, không body | 200, body ApiResponse |

Xem [controller MyBatis](../../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryController.java) và [controller JPA](../../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryController.java). Dùng token do đúng backend cấp; không dùng lại token MyBatis chỉ vì cả hai chạy localhost. Lấy payload login và quyền từ README/source từng project.

## Bảng cần tự hoàn thành

| Câu hỏi | MyBatis | JPA |
| --- | --- | --- |
| Ai quyết định SQL đọc/ghi? | Tự tìm method và XML | Tìm repository, query và SQL thực tế |
| Sửa field object khi nào ghi DB? | Chỉ ra lời gọi UPDATE | Phân tích entity có được quản lý và transaction không |
| ID có từ thời điểm nào? | Theo generated key | Theo strategy và thao tác persist/save |
| Quan hệ Product/Category được tải thế nào? | Xem JOIN/resultMap | Xem fetch plan và query; không dừng ở chữ LAZY |
| DTO được dựng ở đâu? | Theo code mapping thủ công | Theo mapper và code gọi mapper |
| Soft delete tác động tên trùng thế nào? | Đọc constraint/query | Đọc schema và predicate riêng |
| Transaction bảo vệ thao tác nào? | Liệt kê mapper calls | Liệt kê thao tác entity/query và thời điểm kiểm chứng |

Một setter không tự chứng minh đã commit ở cả hai cách. Với JPA, phải xét persistence context, entity được quản lý, flush và transaction. Chỉ kết luận theo tình huống đã đọc/kiểm tra.

## Thực hành ngày 20 đến 22

- Chạy test JPA bằng JDK 21.
- Theo một CRUD và đối chiếu với luồng MyBatis đã tự làm.
- Đọc ProductRepository để giải thích fetch plan; nếu đo số query, ghi cấu hình và số query thật.
- Đọc test service và integration để phân biệt điều gì được chứng minh.
- Bài thực hành trong phạm vi mặc định: tự viết test tích hợp tạo Category, PUT đổi description rồi GET bằng request mới kiểm `data.description`; thêm case name trắng bị 400 khi đủ quyền. Tái dùng cách xác thực/quyền trong IntegrationTest; có thể dùng tài khoản fixture của profile test, không phụ thuộc DB hoặc admin đang chạy ở local. Dùng tên Category riêng. Chốt file test trước khi viết, kiểm field được đổi và field phải giữ nguyên.
- Sửa N+1/business logic JPA là mở rộng. Nếu cần bù nền MyBatis, bàn giảm phạm vi và ghi bài test JPA chưa làm; không thay bài viết test bằng đọc source rồi vẫn đánh dấu đạt.

Bản đối chiếu nộp phải có ít nhất một ví dụ với input/output, một nhận xét về transaction và một điều chưa kiểm chứng. Tập trung vào CRUD, test và cơ chế đã chọn trong các buổi JPA; không yêu cầu viết lại toàn bộ backend.
