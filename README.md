# Học Java Fullstack và các project Spring Boot tham chiếu

## Lộ trình đang học

Trên nhánh `vnpt-fullstack-2026`, bắt đầu tại **[Java Fullstack hướng VNPT](vnpt-fullstack-2026/README.md)**: học mới từ nền Java, SQL/HTTP, Spring/JPA/PostgreSQL và Angular/TypeScript, rồi Security/IAM và vận hành. Không hạn thời gian, bài có thể chia nhiều buổi. Xem [roadmap](vnpt-fullstack-2026/ROADMAP.md), [catalog](vnpt-fullstack-2026/CATALOG.md) và [S00-L01](vnpt-fullstack-2026/lessons/S00-L01.md). Tạo tài liệu không phải tiến độ học.

[Bộ Java Backend/Security trước đây](learning-path/README.md) được giữ nguyên với PROMPT/STATE riêng; không kế thừa bài làm, điểm hoặc baseline của nó sang bộ Fullstack.

[Bộ 30 ngày cũ](learning-speedrun/month-01/README.md) được giữ làm tài liệu tham khảo và lưu bài làm; không áp lịch cũ vào lộ trình mới. Hai project dưới đây là source/giáo trình tham chiếu.

Repository có hai project độc lập để học nền tảng và đối chiếu cách triển khai database.

```text
learning_spring_code+doc/
  vnpt-fullstack-2026/   Bộ học mới, kiến thức/bài/TXT/contract riêng
  learning-path/        Bộ Backend/Security trước đây, giữ nguyên
  01-springboot-jpa/
    backend/       Java 21, JPA, Lombok, MapStruct
    frontend/      React/TypeScript tùy chọn
    documents/     Toàn bộ giáo trình và ghi chú đã có
    README.md
  02-springboot-mybatis/
    backend/       Java 17, MyBatis, SQL XML, Java viết tường minh
    documents/     Lộ trình riêng, STS, SourceTree, bài tập
    README.md
  .github/         CI chạy cả hai backend
  .gitignore
  README.md
```

## Chọn project để học

| Project | Nội dung đã có | Điểm bắt đầu |
|---|---|---|
| [01-springboot-jpa](01-springboot-jpa/README.md) | Project quản lý đơn hàng và giáo trình hiện tại, gồm auth/security, order, frontend tùy chọn | [Giáo trình JPA](01-springboot-jpa/documents/00_READ_ME_FIRST.md) |
| [02-springboot-mybatis](02-springboot-mybatis/README.md) | Backend bán hàng Java 17/MyBatis, comment tiếng Việt, sách 24 chương, test H2/PostgreSQL; không Lombok/MapStruct | [Giáo trình MyBatis](02-springboot-mybatis/documents/00_READ_ME_FIRST.md) |

Thư mục thứ hai mô phỏng các lựa chọn công nghệ bạn được chia sẻ. Phiên bản Spring Boot, database và quy trình cụ thể của công ty vẫn cần thông tin thực tế; đây không phải bản sao dự án nội bộ của họ. Java 17 là phiên bản JDK, khác với phiên bản Spring Boot.

Project MyBatis đã có Category, Product, Customer, Auth/Role/Permission, Order/Detail và Report. Source có comment tiếng Việt chi tiết, đi cùng sách và kịch bản thực hành. Payment, refund/return/invoice, tax/discount và vận hành production đầy đủ nằm ngoài phạm vi hiện tại.

## Chạy và test từ thư mục gốc

Project JPA dùng JDK 21:

```powershell
cd 01-springboot-jpa/backend
.\mvnw.cmd clean verify
```

Mở terminal khác, dùng JDK 17 cho MyBatis:

```powershell
cd 02-springboot-mybatis/backend
.\mvnw.cmd clean verify
```

Mỗi backend có Maven Wrapper riêng. Test dùng H2 nên không cần bật Docker; hướng dẫn chạy PostgreSQL và API nằm trong README của từng project.

| Cấu hình local | JPA | MyBatis |
|---|---|---|
| API | `8080` | `8081` |
| PostgreSQL trên máy host | `5432` | `5433` |

`.git/`, `.github/`, `.gitignore` và cấu hình công cụ Codex ở gốc được dùng chung. SourceTree mở repository tại thư mục gốc này; STS có thể import từng `backend/pom.xml` làm Maven project riêng.
