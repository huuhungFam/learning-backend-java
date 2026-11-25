# Đối chiếu JPA sau khi đã học MyBatis

Chỉ bắt đầu tuyến này ở ngày 11 hoặc khi người học yêu cầu đổi nhịp. Dùng Java 21 trong backend JPA, tách với terminal Java 17.

## Mở đúng những file tương ứng

| Vấn đề | MyBatis | JPA |
| --- | --- | --- |
| Điểm bắt đầu | [CategoryService](../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java) | [CategoryService](../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryService.java) |
| Truy cập DB | [CategoryMapper.java](../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryMapper.java) và [XML](../02-springboot-mybatis/backend/src/main/resources/mapper/CategoryMapper.xml) | [CategoryRepository](../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryRepository.java) |
| Model | [Category](../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/Category.java) | [Category entity](../01-springboot-jpa/backend/src/main/java/com/learning/category/Category.java) |
| JOIN và quan hệ | [ProductMapper.xml](../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml) | [ProductRepository](../01-springboot-jpa/backend/src/main/java/com/learning/product/ProductRepository.java) và [entity](../01-springboot-jpa/backend/src/main/java/com/learning/product/Product.java) |
| Giao dịch | [OrderService](../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java) | [OrderService](../01-springboot-jpa/backend/src/main/java/com/learning/order/OrderService.java) |

Đọc code thực tế trước khi suy luận: tên module giống nhau không bảo đảm JSON, endpoint hoặc query parameter giống nhau.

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

## Thực hành ngày 11 và 12

- Chạy test JPA bằng JDK 21.
- Theo một CRUD và đối chiếu với luồng MyBatis đã tự làm.
- Đọc ProductRepository để giải thích fetch plan; nếu đo số query, ghi cấu hình và số query thật.
- Đọc test service và integration để phân biệt điều gì được chứng minh.
- Làm một thay đổi nhỏ đã chốt và viết test, hoặc dùng bài đọc/debug nếu MyBatis còn lỗ hổng.

Bản đối chiếu nộp phải có ít nhất một ví dụ với input/output, một nhận xét về transaction và một điều chưa kiểm chứng. Không yêu cầu viết lại toàn bộ backend bằng JPA trong hai ngày.
