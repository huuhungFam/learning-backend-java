# Stage build có Maven và JDK 17 để biên dịch đúng toolchain.
FROM maven:3.9.9-eclipse-temurin-17 AS build
# Mọi lệnh COPY/RUN tiếp theo dùng thư mục này.
WORKDIR /workspace
# Copy pom trước để cache phần dependency khi source thay đổi.
COPY pom.xml .
# Tải dependency; không cần Maven cài trên máy host.
RUN mvn -B dependency:go-offline
# Copy source và migration/XML mapper.
COPY src ./src
# CI/local đã chạy test; image build chỉ đóng JAR, không cần Docker lồng nhau cho Testcontainers.
RUN mvn -B package -DskipTests
# Image runtime chỉ cần JRE, không cần Maven/compiler.
FROM eclipse-temurin:17-jre
# Thư mục ứng dụng.
WORKDIR /app
# Tạo user riêng thay vì chạy Java bằng root.
RUN useradd --system --uid 10001 spring
# Chỉ mang artifact cần chạy sang image runtime.
COPY --from=build /workspace/target/mybatis-order-learning-0.0.1-SNAPSHOT.jar app.jar
# Chạy với user ít quyền.
USER spring
# Ghi metadata cổng HTTP của app.
EXPOSE 8081
# Exec form để JVM nhận signal dừng container.
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
