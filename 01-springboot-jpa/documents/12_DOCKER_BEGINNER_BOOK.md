# Docker từ số 0 cho Java, Spring Boot và PostgreSQL

> Giáo trình nhập môn bám sát project **Mini Order Management**
> Đối tượng: người mới chưa từng dùng container
> Mục tiêu: hiểu, chạy, debug và tự đóng gói được ứng dụng Spring Boot bằng Docker

---

## Cách dùng cuốn sách

Để chạy project, ưu tiên chương 1–10 và 13–15; gặp lỗi thì tra chương 19. Chương 11–12 giải thích sâu build/profiles, chương 16–18 dành cho đóng gói/triển khai, chương 21–25 là kiến thức vận hành mở rộng. Không cần hoàn thành Kubernetes/cloud trước khi học CRUD.

Đừng học Docker bằng cách thuộc lệnh. Hãy luôn trả lời bốn câu hỏi:

1. Ta đang tạo **image** hay chạy **container**?
2. Dữ liệu nằm trong container hay **volume**?
3. Hai chương trình nói chuyện qua **host port** hay **Docker network**?
4. Cấu hình đến từ Dockerfile, Compose hay biến môi trường?

Tài liệu dùng chính ba file đang có trong project:

```text
backend/Dockerfile          # Cách build image cho Spring Boot
backend/.dockerignore       # File không gửi vào build context
backend/docker-compose.yml  # Chạy PostgreSQL hoặc cả PostgreSQL + backend
```

Các lệnh trong cuốn này giả định terminal đang đứng tại thư mục `backend/`:

```powershell
cd backend
```

### Hai cách chạy project hiện tại

Cách học/debug code thuận tiện nhất: chỉ chạy PostgreSQL bằng Docker, backend chạy trên máy:

```powershell
docker compose up -d
.\mvnw.cmd spring-boot:run
```

Cách chạy cả PostgreSQL và backend trong Docker:

```powershell
docker compose --profile full up --build
```

### Bản đồ khi chỉ chạy database

```text
Spring Boot trên máy host
localhost:8080
       │
       │ jdbc:postgresql://localhost:5432/mini_order_db
       ▼
Docker published port 5432
       │
       ▼
Container mini-order-pg:5432
       │
       ▼
Named volume pgdata
```

### Bản đồ khi chạy profile `full`

```text
Browser
  │ localhost:8080
  ▼
Host port 8080 ──► app container:8080
                         │
                         │ jdbc:postgresql://postgres:5432/mini_order_db
                         ▼
                  postgres container:5432
                         │
                         ▼
                    volume pgdata
```

Điểm quan trọng: trong container `app`, `localhost` là chính container `app`, không phải container PostgreSQL. Vì vậy app dùng hostname `postgres`, là tên service trong Compose.

---

## Mục lục

1. [Vấn đề Docker giải quyết](#1-vấn-đề-docker-giải-quyết)
2. [Image, container, registry và Docker Engine](#2-image-container-registry-và-docker-engine)
3. [Cài đặt và kiểm tra môi trường](#3-cài-đặt-và-kiểm-tra-môi-trường)
4. [Các lệnh Docker căn bản](#4-các-lệnh-docker-căn-bản)
5. [Đọc docker-compose.yml của project](#5-đọc-docker-composeyml-của-project)
6. [Port và network](#6-port-và-network)
7. [Volume và dữ liệu bền vững](#7-volume-và-dữ-liệu-bền-vững)
8. [Biến môi trường và cấu hình Spring Boot](#8-biến-môi-trường-và-cấu-hình-spring-boot)
9. [Healthcheck, depends_on và restart policy](#9-healthcheck-depends_on-và-restart-policy)
10. [Dockerfile của Spring Boot](#10-dockerfile-của-spring-boot)
11. [Layer, cache, build context và .dockerignore](#11-layer-cache-build-context-và-dockerignore)
12. [Docker Compose profiles](#12-docker-compose-profiles)
13. [Quan sát và debug container](#13-quan-sát-và-debug-container)
14. [Làm việc với PostgreSQL trong container](#14-làm-việc-với-postgresql-trong-container)
15. [Backup và restore database](#15-backup-và-restore-database)
16. [Đóng gói frontend](#16-đóng-gói-frontend)
17. [Docker trong development và production](#17-docker-trong-development-và-production)
18. [Bảo mật và tối ưu image](#18-bảo-mật-và-tối-ưu-image)
19. [Các lỗi thường gặp](#19-các-lỗi-thường-gặp)
20. [Bài thực hành và phiếu tự kiểm tra](#20-bài-thực-hành-và-phiếu-tự-kiểm-tra)
21. [Linux căn bản cho Backend và Docker](#21-linux-căn-bản-cho-backend-và-docker)
22. [Git workflow từ feature đến Pull Request](#22-git-workflow-từ-feature-đến-pull-request)
23. [CI/CD bằng GitHub Actions](#23-cicd-bằng-github-actions)
24. [Logging, metrics, traces và Actuator](#24-logging-metrics-traces-và-actuator)
25. [System Design, Kubernetes và Cloud](#25-system-design-kubernetes-và-cloud-đủ-dùng-fresher)

---

## 1. Vấn đề Docker giải quyết

Không dùng Docker, mỗi người phải tự cài đúng phiên bản PostgreSQL, tạo database, user, password và cấu hình service. Máy này chạy được nhưng máy khác lỗi vì môi trường khác nhau.

Docker đóng gói môi trường chạy thành image. Từ cùng image, ta tạo ra các container gần như nhất quán trên những máy hỗ trợ Docker.

### Ví dụ trong project

Project yêu cầu PostgreSQL 15. Thay vì cài PostgreSQL trực tiếp lên Windows, Compose dùng:

```yaml
image: postgres:15-alpine
```

Docker tải image chính thức và chạy một PostgreSQL biệt lập.

### Docker không phải máy ảo hoàn chỉnh

Máy ảo thường chứa cả hệ điều hành khách và kernel riêng. Container chia sẻ kernel của host hoặc VM Linux mà Docker Desktop quản lý, nên thường nhẹ và khởi động nhanh hơn.

Trên Windows, Docker Desktop thường chạy Linux containers qua WSL 2/VM. Vì vậy đường dẫn, permission và line ending đôi khi có hành vi Linux dù máy host là Windows.

### Docker không tự giải quyết mọi thứ

Docker không thay thế:

- Thiết kế hệ thống tốt.
- Migration database.
- Quản lý secret.
- Monitoring và backup.
- CI/CD.
- Kiến thức network và Linux cơ bản.

Docker làm môi trường có thể lặp lại hơn, nhưng image sai vẫn tạo ra container sai một cách rất nhất quán.

---

## 2. Image, container, registry và Docker Engine

### Image

Image là mẫu chỉ đọc dùng để tạo container. Nó gồm nhiều layer: hệ điều hành nền tối thiểu, runtime, thư viện và ứng dụng.

```text
eclipse-temurin:21-jre
        + app.jar
        + metadata/command
        = image backend
```

### Container

Container là một instance đang chạy của image, có process, filesystem ghi tạm, network và cấu hình riêng.

Một image có thể tạo nhiều container:

```text
backend image
   ├── app container 1
   ├── app container 2
   └── app container 3
```

### Registry

Registry là kho lưu image. Docker Hub là registry phổ biến. Khi chạy `postgres:15-alpine`, Docker tìm image local trước, nếu chưa có thì pull từ registry.

### Docker Engine

Docker CLI gửi yêu cầu tới Docker daemon/Engine. Engine build image, tạo network, volume và container.

```text
docker CLI → Docker Engine → images / containers / networks / volumes
```

### So sánh nhanh

| Khái niệm | Cách nhớ |
|---|---|
| Dockerfile | Công thức tạo image |
| Image | Khuôn đóng gói bất biến |
| Container | Một lần chạy của image |
| Registry | Kho lưu và phân phối image |
| Volume | Nơi dữ liệu sống ngoài vòng đời container |
| Network | Mạng để container tìm và nói chuyện với nhau |
| Compose | Bản mô tả nhiều service cùng hệ thống |

---

## 3. Cài đặt và kiểm tra môi trường

Trên Windows, cài Docker Desktop và bật WSL 2 theo hướng dẫn của Docker. Sau đó kiểm tra:

```powershell
docker --version
docker compose version
docker info
```

Project hiện được kiểm tra với Docker Engine và Docker Compose plugin hiện đại. Cú pháp dùng là:

```powershell
docker compose
```

Không dùng bản lệnh cũ có dấu gạch nối `docker-compose` nếu không có lý do tương thích.

### Chạy thử container đầu tiên

```powershell
docker run --rm hello-world
```

- `docker run`: tạo và chạy container.
- `--rm`: tự xóa container sau khi kết thúc.
- `hello-world`: tên image.

### Kiểm tra tài nguyên

Docker Desktop cần đủ RAM và dung lượng đĩa. Nếu build Java chậm hoặc container bị kill, kiểm tra giới hạn tài nguyên của Docker Desktop/WSL.

---

## 4. Các lệnh Docker căn bản

### Image

```powershell
docker image ls
docker pull postgres:15-alpine
docker image inspect postgres:15-alpine
```

### Container

```powershell
docker container ls
docker container ls -a
docker container inspect mini-order-pg
docker container logs mini-order-pg
docker container stop mini-order-pg
docker container start mini-order-pg
```

Lệnh rút gọn `docker ps`, `docker logs`, `docker stop` vẫn hợp lệ, nhưng tên đầy đủ giúp người mới hiểu đang thao tác tài nguyên nào.

### Compose

```powershell
docker compose up
docker compose up -d
docker compose ps
docker compose logs
docker compose stop
docker compose start
docker compose down
```

- `up`: tạo các tài nguyên thiếu và chạy service.
- `-d`: detached, chạy nền.
- `stop`: dừng nhưng giữ container.
- `down`: dừng và xóa container/network do Compose tạo.

### Cảnh báo về dữ liệu

```powershell
docker compose down -v
```

`-v` xóa cả named volume của Compose. Với project này, dữ liệu PostgreSQL trong `pgdata` sẽ mất. Chỉ dùng khi chủ ý reset database và đã chấp nhận mất dữ liệu hoặc đã backup.

### Xem cấu hình Compose đã được hợp nhất

```powershell
docker compose config
docker compose --profile full config
```

Lệnh này rất hữu ích để phát hiện YAML sai và xem biến môi trường/profile đã được giải quyết ra sao.

---

## 5. Đọc docker-compose.yml của project

File hiện tại có hai service và một named volume:

```yaml
services:
  postgres:
    image: postgres:15-alpine
    container_name: mini-order-pg
    environment:
      POSTGRES_DB: mini_order_db
      POSTGRES_USER: admin
      POSTGRES_PASSWORD: admin_password
    ports:
      - "5432:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data
    restart: unless-stopped
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U admin -d mini_order_db"]
      interval: 5s
      timeout: 3s
      retries: 10

  app:
    profiles: ["full"]
    build: .
    environment:
      DB_URL: jdbc:postgresql://postgres:5432/mini_order_db
      DB_USERNAME: admin
      DB_PASSWORD: admin_password
      JWT_SECRET: ${JWT_SECRET:-LqK0N3R+sM/4M5+vB2qV7M9wH4mG2jT1uF6yL8wP2cE=}
      CORS_ALLOWED_ORIGINS: ${CORS_ALLOWED_ORIGINS:-http://localhost:5173}
    ports:
      - "8080:8080"
    depends_on:
      postgres:
        condition: service_healthy

volumes:
  pgdata:
```

### `services`

Mỗi service mô tả một loại container. Compose thường tạo một container cho mỗi service, nhưng có thể scale service phù hợp.

### `image` và `build`

- `postgres` dùng image có sẵn `postgres:15-alpine`.
- `app` dùng `build: .`, nghĩa là build Dockerfile từ thư mục hiện tại.

### `container_name`

Project đặt tên cố định `mini-order-pg` để dễ nhận diện. Trong hệ thống cần scale hoặc chạy nhiều bản cùng lúc, tên cố định có thể gây xung đột; khi đó nên để Compose tự đặt tên.

### `environment`

Đưa biến môi trường vào process trong container. Các biến `POSTGRES_*` được entrypoint của image PostgreSQL đọc khi khởi tạo data directory lần đầu.

Lưu ý: đổi `POSTGRES_PASSWORD` sau khi volume đã được tạo không tự đổi password user trong database cũ.

### `volumes`

```yaml
- pgdata:/var/lib/postgresql/data
```

Phần trái là named volume. Phần phải là thư mục PostgreSQL lưu dữ liệu trong container.

---

## 6. Port và network

### Cú pháp publish port

```yaml
ports:
  - "5432:5432"
```

Cách đọc:

```text
HOST_PORT:CONTAINER_PORT
5432       5432
```

Spring Boot chạy trên máy host truy cập PostgreSQL qua `localhost:5432`.

### Network mặc định của Compose

Compose tự tạo một network. Service tìm nhau bằng tên service:

```text
app → postgres:5432
```

Không cần biết IP container vì IP có thể đổi.

### Ba ý nghĩa khác nhau của localhost

```text
Từ Windows host:          localhost = Windows host
Từ app container:         localhost = app container
Từ postgres container:    localhost = postgres container
```

Vì vậy cấu hình theo nơi app chạy:

```yaml
# Backend chạy trên máy
DB_URL=jdbc:postgresql://localhost:5432/mini_order_db

# Backend chạy trong Compose
DB_URL=jdbc:postgresql://postgres:5432/mini_order_db
```

### Container giao tiếp nội bộ không cần publish port

Nếu chỉ app container cần nói chuyện với PostgreSQL, production có thể không publish `5432` ra host. Hai service vẫn giao tiếp qua network nội bộ. Project publish 5432 vì tiện học và kết nối công cụ database từ máy.

### Port bị chiếm

Nếu máy đã có PostgreSQL dùng port 5432, đổi host port:

```yaml
ports:
  - "5433:5432"
```

Backend chạy trên host phải dùng `localhost:5433`; backend trong Compose vẫn dùng `postgres:5432`.

---

## 7. Volume và dữ liệu bền vững

Filesystem ghi của container không nên là nơi duy nhất chứa dữ liệu quan trọng. Xóa container có thể làm mất dữ liệu trong lớp ghi đó.

### Named volume

Project khai báo:

```yaml
volumes:
  pgdata:
```

Docker quản lý vị trí vật lý. Xem volume:

```powershell
docker volume ls
docker volume inspect backend_pgdata
```

Với terminal tại `backend/` và không override project name, tên thường là `backend_pgdata`. Nếu dùng `-p`, `COMPOSE_PROJECT_NAME` hoặc volume cũ từ trước khi đổi cấu trúc thư mục, hãy lấy đúng tên từ `docker volume ls` rồi mới inspect.

### Vòng đời

```powershell
docker compose down
docker compose up -d
```

Dữ liệu vẫn còn vì volume không bị xóa.

```powershell
docker compose down -v
```

Dữ liệu bị xóa cùng volume.

### Named volume và bind mount

| Loại | Ví dụ | Phù hợp |
|---|---|---|
| Named volume | `pgdata:/var/lib/postgresql/data` | Dữ liệu database |
| Bind mount | `./src:/workspace/src` | Chia sẻ source khi development |

Bind mount phụ thuộc filesystem host, permission và hiệu năng. Named volume thường phù hợp hơn cho database.

### Không copy volume bằng File Explorer

Để backup database, ưu tiên công cụ logic như `pg_dump`. Copy trực tiếp file data khi PostgreSQL đang chạy có thể tạo backup không nhất quán.

---

## 8. Biến môi trường và cấu hình Spring Boot

`application.yml` dùng placeholder có giá trị mặc định:

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/mini_order_db}
    username: ${DB_USERNAME:admin}
    password: ${DB_PASSWORD:admin_password}

jwt:
  secret: ${JWT_SECRET:LqK0N3R+sM/4M5+vB2qV7M9wH4mG2jT1uF6yL8wP2cE=}
```

Cách đọc `${DB_URL:giá-trị-mặc-định}`:

- Nếu có environment variable `DB_URL`, dùng nó.
- Nếu không có, dùng phần sau dấu `:`.

### Vì sao cấu hình externalized?

Cùng một image có thể chạy ở dev, staging và production bằng cấu hình khác, không cần build lại.

```text
Một app image
  ├── dev: DB_URL tới database dev
  ├── staging: DB_URL tới database staging
  └── production: DB_URL tới database production
```

### Compose interpolation và container environment

Hai việc dễ nhầm:

```yaml
JWT_SECRET: ${JWT_SECRET:-LqK0N3R+sM/4M5+vB2qV7M9wH4mG2jT1uF6yL8wP2cE=}
```

Compose lấy `JWT_SECRET` từ môi trường host hoặc `.env`; nếu thiếu dùng default, rồi truyền kết quả vào container.

### Dùng `.env` cho local

Ví dụ minh họa, không commit secret thật:

```dotenv
JWT_SECRET=LqK0N3R+sM/4M5+vB2qV7M9wH4mG2jT1uF6yL8wP2cE=
CORS_ALLOWED_ORIGINS=http://localhost:5173
```

Kiểm tra `.gitignore` trước khi tạo file chứa secret. Production nên dùng secret manager của nền tảng thay vì file `.env` nằm cạnh source.

Giá trị trên là khóa demo công khai của project, chỉ dùng local. `JwtTokenProvider` giải mã Base64 rồi tạo HMAC key, nên một câu chữ tùy ý không phải secret hợp lệ. Khi tự tạo khóa, dùng ít nhất 32 byte ngẫu nhiên an toàn rồi mã hóa Base64; không dùng lại khóa demo khi triển khai.

### Xem biến trong container

```powershell
docker compose --profile full exec app printenv DB_URL
```

Không in secret ra terminal/log nếu không cần thiết.

---

## 9. Healthcheck, depends_on và restart policy

### Process chạy không đồng nghĩa service sẵn sàng

PostgreSQL container có thể đã “running” nhưng database vẫn đang khởi tạo. Healthcheck kiểm tra khả năng nhận kết nối:

```yaml
healthcheck:
  test: ["CMD-SHELL", "pg_isready -U admin -d mini_order_db"]
  interval: 5s
  timeout: 3s
  retries: 10
```

Xem trạng thái:

```powershell
docker compose ps
docker inspect --format '{{json .State.Health}}' mini-order-pg
```

### `depends_on`

```yaml
depends_on:
  postgres:
    condition: service_healthy
```

Compose chờ PostgreSQL healthy rồi mới bắt đầu app. Tuy vậy, ứng dụng production vẫn nên chịu được database tạm mất kết nối và có chiến lược retry phù hợp; dependency có thể hỏng sau khi startup.

### Restart policy

```yaml
restart: unless-stopped
```

Docker khởi động lại container khi lỗi/daemon restart, trừ khi người vận hành đã chủ động stop. Restart không chữa lỗi cấu hình; container sai có thể lặp crash liên tục.

### Health của Spring Boot

Project có Actuator:

```text
http://localhost:8080/actuator/health
```

Có thể bổ sung healthcheck cho service `app` trong bài thực hành. Healthcheck nên nhẹ, nhanh và phản ánh mức sẵn sàng cần thiết.

---

## 10. Dockerfile của Spring Boot

Dockerfile hiện tại:

```dockerfile
# syntax=docker/dockerfile:1

FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --no-create-home --uid 10001 --shell /usr/sbin/nologin spring
COPY --from=build /workspace/target/*.jar app.jar
USER spring
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
```

### Dòng 1: build stage

```dockerfile
FROM maven:3.9.9-eclipse-temurin-21 AS build
```

Stage này có Maven và JDK 21 để biên dịch. `AS build` đặt tên cho stage.

### `WORKDIR`

```dockerfile
WORKDIR /workspace
```

Tạo/chuyển thư mục làm việc. Các lệnh tương đối sau đó chạy từ đây.

### Cache dependency Maven bằng BuildKit

```dockerfile
COPY pom.xml .
COPY src ./src
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B clean package -DskipTests
```

BuildKit giữ Maven local repository ở cache `/root/.m2`. Khi source hoặc `pom.xml` đổi, Maven vẫn tái sử dụng các artifact đã tải và chỉ lấy phần còn thiếu. Cách này tránh việc `dependency:go-offline` cố phân giải cả dependency tùy chọn không dùng đến của một số plugin/thư viện. Source được biên dịch thành JAR trong `/workspace/target`.

`-DskipTests` làm build image nhanh hơn nhưng nghĩa là Docker build không chạy test. Quy trình CI nên chạy test ở bước riêng trước khi xuất bản image.

### Runtime stage

```dockerfile
FROM eclipse-temurin:21-jre
```

Image cuối chỉ cần JRE để chạy, không cần Maven và source. Đây là multi-stage build, giúp image runtime nhỏ và ít công cụ thừa hơn.

### User không phải root

```dockerfile
RUN useradd --no-create-home --uid 10001 --shell /usr/sbin/nologin spring
USER spring
```

Process Java chạy bằng user quyền thấp. Nếu ứng dụng bị khai thác, tác động trong container bị hạn chế hơn so với root.

### Copy artifact giữa stage

```dockerfile
COPY --from=build /workspace/target/*.jar app.jar
```

Chỉ JAR được đưa sang runtime stage; Maven cache và source không đi theo.

### `EXPOSE`

```dockerfile
EXPOSE 8080
```

Đây là metadata cho biết app nghe ở port 8080. Nó không tự publish port ra host. Compose vẫn cần:

```yaml
ports:
  - "8080:8080"
```

### `ENTRYPOINT`

```dockerfile
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
```

Khi container chạy, process chính là Java. Dạng JSON/exec giúp signal được chuyển trực tiếp hơn so với shell form.

---

## 11. Layer, cache, build context và .dockerignore

### Layer cache

Mỗi instruction có thể tạo layer/cache step. Thứ ít đổi nên đặt trước, thứ hay đổi đặt sau:

```text
Base Maven/JDK           ít đổi
pom.xml + dependencies   đổi khi thêm thư viện
source code              đổi thường xuyên
package                  chạy lại khi source đổi
```

### Build context

```powershell
docker build -t mini-order-app:local .
```

Dấu `.` là build context. Docker chỉ `COPY` được file trong context. Context quá lớn làm build chậm và có nguy cơ gửi file không cần thiết tới builder.

### `.dockerignore`

Project loại trừ:

```text
target
.git
.idea
.vscode
*.log
```

Lợi ích:

- Build context nhỏ hơn.
- Tránh copy artifact cũ.
- Không gửi lịch sử Git, IDE config hoặc log. Frontend nằm ngoài build context `backend/` nên không được gửi vào build này.
- Giảm nguy cơ vô tình đưa file nhạy cảm vào build context.

`.dockerignore` không phải cơ chế quản lý secret hoàn chỉnh. Không đặt secret trong source/context ngay từ đầu.

### Build và xem image

```powershell
docker build -t mini-order-app:local .
docker image ls mini-order-app
docker image history mini-order-app:local
```

### Tag image

```text
repository:tag
mini-order-app:1.0.0
mini-order-app:git-abc1234
```

Không chỉ dựa vào `latest` trong quy trình cần rollback và truy vết. Dùng version hoặc commit SHA bất biến.

---

## 12. Docker Compose profiles

Service `app` có:

```yaml
profiles: ["full"]
```

Vì vậy lệnh mặc định chỉ chạy PostgreSQL:

```powershell
docker compose up -d
```

Kích hoạt profile để chạy cả app:

```powershell
docker compose --profile full up --build
```

### Vì sao profile hữu ích trong project này?

- Khi học code: database trong Docker, app chạy từ IDE để breakpoint nhanh.
- Khi kiểm tra đóng gói: cả app và database chạy trong Docker.
- Không cần duy trì hai file Compose gần giống nhau.

### Xem service đang chạy

```powershell
docker compose ps
docker compose --profile full ps
```

### Build lại app khi code đổi

Dockerfile copy source lúc build, không mount source. Sau khi sửa code:

```powershell
docker compose --profile full up -d --build app
```

Nếu chỉ restart container mà không build lại, container vẫn chạy image cũ.

### Chỉ định service

```powershell
docker compose up -d postgres
docker compose --profile full build app
docker compose --profile full logs -f app
```

---

## 13. Quan sát và debug container

### Trạng thái tổng quát

```powershell
docker compose --profile full ps
docker stats
```

`docker stats` hiển thị CPU, memory, network và I/O đang dùng.

### Logs

```powershell
docker compose logs postgres
docker compose --profile full logs app
docker compose --profile full logs -f --tail 100 app
```

- `-f`: theo dõi log mới.
- `--tail 100`: chỉ lấy 100 dòng cuối.

Project có request ID trong log. Khi response có `X-Request-Id`, tìm ID đó để lần request qua backend.

### Exec vào container đang chạy

```powershell
docker compose exec postgres psql -U admin -d mini_order_db
docker compose --profile full exec app printenv DB_URL
```

`exec` chạy process mới trong container đang chạy. Runtime image của app tối giản có thể không có `bash`, `curl` hoặc công cụ mạng; đó không phải lỗi Docker.

### Inspect

```powershell
docker inspect mini-order-pg
docker inspect --format '{{.State.Status}}' mini-order-pg
docker inspect --format '{{.State.Health.Status}}' mini-order-pg
```

### Xem process

```powershell
docker compose top
```

### Debug theo tầng

```text
1. Docker daemon chạy chưa?
2. Container có running không?
3. Health có healthy không?
4. Log báo gì?
5. Port có publish đúng không?
6. App dùng đúng hostname/credential không?
7. Network và DNS service name có hoạt động không?
8. Database schema/migration có đúng không?
```

---

## 14. Làm việc với PostgreSQL trong container

### Mở `psql`

```powershell
docker compose exec postgres psql -U admin -d mini_order_db
```

Một số lệnh bên trong `psql`:

```text
\l                 liệt kê database
\dt                liệt kê bảng
\d products        mô tả bảng products
SELECT * FROM flyway_schema_history;
SELECT id, name, stock_quantity FROM products;
\q                 thoát
```

### Chạy một câu SQL không vào shell tương tác

```powershell
docker compose exec postgres psql -U admin -d mini_order_db -c "SELECT current_database();"
```

Không đưa password production trực tiếp vào command vì có thể xuất hiện trong shell history hoặc process list.

### Flyway và volume

Lần đầu database trống, Spring Boot chạy migration `V1`, `V2`, ... và ghi lịch sử. Lần sau dùng lại volume, Flyway chỉ chạy migration mới.

Nếu sửa migration cũ đã chạy, checksum có thể không khớp. Hướng đúng trong dự án dùng chung là khôi phục migration cũ và tạo file phiên bản mới.

### Reset local database có chủ ý

Chỉ khi chấp nhận mất toàn bộ dữ liệu local:

```powershell
docker compose down -v
docker compose up -d
```

Sau đó chạy Spring Boot để Flyway tạo lại schema và seed data.

---

## 15. Backup và restore database

Backup là phần bắt buộc trước thay đổi có rủi ro. Container và volume không thay thế backup.

### Backup dạng custom

Trong PowerShell, chuyển output nhị phân qua shell có thể cần cẩn trọng. Một cách rõ ràng là tạo file trong container rồi copy ra:

```powershell
docker compose exec postgres pg_dump -U admin -d mini_order_db -Fc -f /tmp/mini_order.dump
docker compose cp postgres:/tmp/mini_order.dump .\mini_order.dump
```

Sau khi xác minh file backup đã tồn tại và có kích thước hợp lý, có thể xóa file tạm trong container nếu muốn.

### Restore vào database test riêng

Không restore đè database đang dùng để “thử xem được không”. Tạo database kiểm tra:

```powershell
docker compose exec postgres createdb -U admin mini_order_restore_test
docker compose cp .\mini_order.dump postgres:/tmp/mini_order.dump
docker compose exec postgres pg_restore -U admin -d mini_order_restore_test --clean --if-exists /tmp/mini_order.dump
```

Sau đó kiểm tra bảng và số dòng trước khi tin backup.

### Backup tốt cần gì?

- Lịch chạy định kỳ.
- Mã hóa nếu chứa dữ liệu nhạy cảm.
- Lưu ngoài máy/container đang chạy.
- Chính sách retention.
- Kiểm thử restore thường xuyên.
- Ghi rõ phiên bản PostgreSQL và quy trình khôi phục.

Backup chưa từng restore thử chỉ là một niềm hy vọng.

---

## 16. Đóng gói frontend

Project hiện chưa chạy frontend trong Compose; frontend chạy bằng Vite dev server trên máy. Đây là lựa chọn dễ học.

### Build frontend

```powershell
cd ..\frontend
npm ci
npm run build
cd ..\backend
```

Vite tạo file tĩnh trong `frontend/dist`.

### Mô hình production phổ biến

```text
Browser
   │
   ▼
Nginx/static hosting
   ├── /            → React files
   └── /api/*       → reverse proxy tới Spring Boot
```

Dockerfile minh họa, chưa được thêm vào project:

```dockerfile
FROM node:24-alpine AS build
WORKDIR /frontend
COPY package.json package-lock.json ./
RUN npm ci
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=build /frontend/dist /usr/share/nginx/html
EXPOSE 80
```

Để SPA routing hoạt động khi refresh URL con, Nginx cần fallback về `index.html`. Đồng thời cấu hình API base URL/reverse proxy phù hợp môi trường.

### Không dùng Vite dev server làm production server

`npm run dev` tối ưu cho phát triển và hot reload, không phải vận hành production. Dùng static hosting/CDN/Nginx hoặc nền tảng frontend phù hợp.

---

## 17. Docker trong development và production

### Development

Mục tiêu: phản hồi nhanh, breakpoint, log rõ.

```text
PostgreSQL trong Docker
Spring Boot chạy IDE/Maven trên host
React chạy Vite trên host
```

Đây là cách mặc định của project.

### Kiểm tra integration gần production hơn

```text
PostgreSQL container
Spring Boot container từ Dockerfile
Frontend build hoặc dev riêng
```

Chạy bằng profile `full`.

### Production cần thêm

- Registry riêng hoặc đáng tin cậy.
- Tag image bất biến.
- Secret manager.
- TLS/HTTPS ở ingress hoặc reverse proxy.
- Resource requests/limits tùy nền tảng.
- Centralized logging và metrics.
- Health/readiness check.
- Backup database.
- Rolling deployment và rollback.
- Quét lỗ hổng image/SBOM.

### Compose có dùng production được không?

Compose phù hợp máy đơn và hệ thống nhỏ nếu vận hành cẩn thận. Khi cần nhiều node, auto-scaling, self-healing phức tạp và rollout nâng cao, tổ chức thường dùng Kubernetes, ECS hoặc nền tảng managed. Đừng học orchestration lớn trước khi hiểu container, network, volume và observability cơ bản.

### Image bất biến

Không vào container production sửa file bằng tay. Hãy sửa source, build image mới, test, deploy image mới và giữ khả năng rollback.

---

## 18. Bảo mật và tối ưu image

### Chạy non-root

Dockerfile hiện đã làm đúng nền tảng:

```dockerfile
USER spring
```

### Dùng base image cụ thể

`eclipse-temurin:21-jre` dễ đọc nhưng tag có thể cập nhật theo thời gian. Quy trình cần tái lập chặt có thể pin digest và dùng công cụ tự động đề xuất cập nhật có kiểm soát.

### Quét image

Tùy công cụ tổ chức dùng, quét OS package và dependency. Không xem “build thành công” là bằng chứng image an toàn.

### Không nhúng secret vào image

Sai:

```dockerfile
ENV JWT_SECRET=secret-production
COPY production-key.pem /app/key.pem
```

Secret có thể tồn tại trong layer/history. Truyền secret lúc runtime qua cơ chế bảo mật của môi trường.

### Giảm bề mặt tấn công

- Runtime image chỉ chứa thứ cần chạy.
- Không cài shell/tool debug thừa chỉ vì tiện.
- Chạy quyền thấp.
- Cập nhật base image có kiểm soát.
- Không publish port không cần thiết.
- Đặt filesystem read-only nếu ứng dụng tương thích.

### Giới hạn tài nguyên

Java cần hiểu memory limit của container. Theo dõi heap, non-heap và native memory. Đừng đặt giới hạn tùy tiện mà không đo. Có thể truyền JVM options qua biến môi trường trong quy trình vận hành, ví dụ giới hạn phần trăm RAM dành cho heap.

### Logs

Ứng dụng container nên ghi log ra stdout/stderr để nền tảng thu thập. Không chỉ ghi file bên trong container vì file biến mất theo vòng đời container và khó tổng hợp.

---

## 19. Các lỗi thường gặp

### Docker daemon không chạy

```text
Cannot connect to the Docker daemon
```

Mở Docker Desktop, chờ Engine sẵn sàng, rồi chạy `docker info`.

### Port 5432 đã được sử dụng

```text
Bind for 0.0.0.0:5432 failed: port is already allocated
```

Một PostgreSQL/container khác đang giữ port. Xác định process/container, dừng đúng đối tượng hoặc đổi host port sang 5433.

### App container không kết nối database

Nếu URL là `localhost:5432` bên trong app container, đổi hostname thành tên service:

```text
jdbc:postgresql://postgres:5432/mini_order_db
```

Kiểm tra `docker compose --profile full logs app` và health của PostgreSQL.

### Đổi password trong Compose nhưng vẫn đăng nhập thất bại

Biến `POSTGRES_PASSWORD` chỉ dùng khi data directory được khởi tạo lần đầu. Volume cũ giữ user/password cũ. Đổi password bằng SQL hoặc chủ ý tạo lại volume nếu dữ liệu local có thể xóa.

### Code mới nhưng container chạy code cũ

Bạn chỉ restart mà chưa build image mới:

```powershell
docker compose --profile full up -d --build app
```

### Container app thoát ngay

Xem log:

```powershell
docker compose --profile full ps -a
docker compose --profile full logs --tail 200 app
```

Nguyên nhân thường là JAR không có, cấu hình database sai, Flyway lỗi, port hoặc secret không hợp lệ.

### PostgreSQL unhealthy

Xem log và health output. Kiểm tra user/database trong healthcheck khớp environment. Máy chậm có thể cần `start_period` hoặc retry hợp lý, nhưng không tăng timeout để che lỗi credential.

### Build tải dependency lại liên tục

Kiểm tra BuildKit có được bật không, cache mount `/root/.m2`, `pom.xml` có đổi không và build context. Dockerfile hiện dùng `RUN --mount=type=cache,target=/root/.m2` để Maven tái sử dụng artifact giữa các lượt build; không thay bằng `dependency:go-offline` nếu chưa kiểm tra cây dependency thực tế.

### `no space left on device`

Kiểm tra usage:

```powershell
docker system df
```

Không chạy prune/xóa volume mù quáng. Xác định image, build cache, container và volume nào thực sự không còn cần; backup dữ liệu trước thao tác xóa.

### Permission denied

Runtime dùng user `spring`. Nếu app cần ghi file, thư mục phải tồn tại và thuộc quyền user đó. Tốt hơn là xác định rõ thư mục ghi, gắn volume nếu cần và không chuyển lại root chỉ để hết lỗi.

### YAML sai indent

YAML phụ thuộc thụt lề. Kiểm tra:

```powershell
docker compose --profile full config
```

Không dùng tab để thụt YAML.

---

## 20. Bài thực hành và phiếu tự kiểm tra

### Bài 1: Quan sát vòng đời database

1. Chạy `docker compose up -d`.
2. Xem `docker compose ps` đến khi healthy.
3. Vào `psql`, tạo một hàng thử.
4. Chạy `docker compose down` rồi `up -d`.
5. Chứng minh dữ liệu vẫn còn.
6. Giải thích vì sao bằng named volume.

Không dùng `down -v` nếu có dữ liệu muốn giữ.

### Bài 2: Chạy toàn bộ backend trong Docker

```powershell
docker compose --profile full up --build
```

Kiểm tra:

- PostgreSQL healthy.
- App kết nối bằng hostname `postgres`.
- `http://localhost:8080/actuator/health` trả kết quả.
- Swagger mở được.
- Log có Flyway migration.

### Bài 3: Thêm healthcheck cho app

Gợi ý cấu hình cần cân nhắc:

```yaml
healthcheck:
  test: ["CMD", "...", "http://localhost:8080/actuator/health"]
  interval: 10s
  timeout: 3s
  retries: 10
  start_period: 30s
```

Runtime image hiện có thể không chứa `curl` hoặc `wget`. Hãy chọn cách kiểm tra tương thích mà không làm phình image vô lý, hoặc dùng công cụ/nền tảng probe từ bên ngoài.

### Bài 4: Tạo cấu hình local không hard-code secret

- Tạo `.env.example` chỉ chứa tên biến và giá trị giả.
- Đảm bảo `.env` thật bị ignore.
- Chạy `docker compose --profile full config` và không chia sẻ output có secret.
- Giải thích vì sao `.env` vẫn không phải secret manager production.

### Bài 5: Backup và restore có kiểm chứng

- Tạo backup bằng `pg_dump`.
- Copy backup ra ngoài container.
- Restore vào database test riêng.
- So sánh số bảng và số bản ghi quan trọng.
- Ghi lại thời gian và lệnh khôi phục.

### Bài 6: Docker hóa frontend

- Tạo Dockerfile multi-stage Node → Nginx.
- Tạo `.dockerignore` riêng cho context frontend.
- Thêm service frontend vào Compose qua profile mới.
- Reverse proxy `/api` tới service app.
- Kiểm tra refresh route và cache static asset.

### Bài 7: Tạo pipeline image

Thiết kế CI theo thứ tự:

```text
Checkout
  ↓
Unit/integration tests
  ↓
Build image
  ↓
Scan image
  ↓
Tag bằng version + commit SHA
  ↓
Push registry
  ↓
Deploy đúng digest
```

### Lộ trình học 7 ngày

| Ngày | Nội dung | Kết quả cần có |
|---|---|---|
| 1 | Image, container, registry | Chạy và quan sát hello-world/Postgres |
| 2 | Compose, port, network | Giải thích được host port và service DNS |
| 3 | Volume | Chứng minh dữ liệu sống qua container |
| 4 | Dockerfile và layer | Build được backend image |
| 5 | Full profile và health | Chạy được app + database |
| 6 | Logs, exec, inspect | Tự tìm lỗi kết nối DB |
| 7 | Backup, security, production | Restore được backup test |

### Phiếu tự kiểm tra

- [ ] Image khác container thế nào?
- [ ] Dockerfile khác `docker-compose.yml` thế nào?
- [ ] `docker compose up`, `stop`, `down` khác nhau thế nào?
- [ ] Vì sao `down -v` nguy hiểm với database?
- [ ] `5432:5432` có hai số mang ý nghĩa gì?
- [ ] Vì sao app container không dùng `localhost` để tìm PostgreSQL?
- [ ] Service name `postgres` được phân giải ở đâu?
- [ ] Named volume giải quyết vấn đề gì?
- [ ] Bind mount khác named volume khi nào?
- [ ] Environment variable đi từ host vào container thế nào?
- [ ] Healthcheck khác “container running” ra sao?
- [ ] `depends_on: condition: service_healthy` giúp gì và không giúp gì?
- [ ] Multi-stage build làm image tốt hơn thế nào?
- [ ] Vì sao copy `pom.xml` trước source?
- [ ] `.dockerignore` có tác dụng gì?
- [ ] `EXPOSE` có tự publish port không?
- [ ] Vì sao process nên chạy non-root?
- [ ] Vì sao không nhúng secret vào image?
- [ ] Cách xem log và chạy `psql` trong container?
- [ ] Cách chứng minh backup thật sự dùng được?

### Câu nhớ cuối cùng

> Image là công thức đã đóng gói, container là một lần chạy, network nối các service, còn volume giữ dữ liệu sống lâu hơn container. Nắm chắc bốn mảnh này, Docker sẽ không còn là một danh sách lệnh bí hiểm.

---

## 21. Linux căn bản cho Backend và Docker

Container production thường chạy Linux, nên backend developer cần đọc log, xem process, quyền file và kiểm tra network dù máy cá nhân là Windows.

### 21.1 Điều hướng và thao tác file

```bash
pwd                         # thư mục hiện tại
ls -la                      # liệt kê cả file ẩn và permission
cd /app                     # đổi thư mục
mkdir -p backups/daily      # tạo cả cây thư mục
cp app.log app.log.bak      # copy
mv old.log archive.log      # đổi tên/di chuyển
rm temp.txt                 # xóa file; kiểm tra path trước khi chạy
```

`rm -rf` có thể xóa cả cây thư mục không qua thùng rác. Không chạy với path mơ hồ, biến chưa kiểm tra hoặc quyền root nếu không cần.

### 21.2 Đọc và tìm nội dung

```bash
cat application.yml
less app.log
grep -n "ERROR" app.log
find /app -name "*.jar" -type f
tail -n 100 app.log
tail -f app.log
```

`less` phù hợp file lớn; `tail -f` theo dõi dòng mới. Trong Docker, ưu tiên ứng dụng log ra stdout/stderr rồi dùng `docker logs` hoặc hệ thống log tập trung, thay vì giữ file log không được quản lý trong container.

### 21.3 Process, signal và kiểm tra HTTP

```bash
ps aux
kill -TERM 1234
kill -KILL 1234       # chỉ dùng khi process không dừng được
curl -i http://localhost:8080/actuator/health
```

`SIGTERM` cho ứng dụng cơ hội graceful shutdown; `SIGKILL` dừng ngay và không cho cleanup. PID 1 trong container có hành vi signal đặc biệt, nên Dockerfile phải để process Java nhận signal đúng.

### 21.4 Permission

```bash
chmod 640 application.yml
chmod +x mvnw
```

Ba nhóm quyền là owner, group, others; `r=4`, `w=2`, `x=1`. `640` nghĩa owner đọc/ghi, group đọc, others không có quyền. Không chữa lỗi bằng `chmod 777`; hãy xác định đúng user/group và quyền tối thiểu.

### 21.5 Pipe và redirect

```bash
ps aux | grep java
curl -s http://localhost:8080/actuator/health > health.json
java -version 2>&1 | less
```

`|` đưa stdout lệnh trước vào stdin lệnh sau; `>` ghi đè file; `>>` nối thêm; `2>&1` gộp stderr vào stdout. Không vô tình ghi secret/token vào log hoặc shell history.

---

## 22. Git workflow từ feature đến Pull Request

### 22.1 Luồng an toàn cơ bản

Với repository đã tồn tại:

```bash
git clone <repository-url>
cd <repository-folder>
```

Với thư mục mới chưa được Git quản lý:

```bash
git init
git remote add origin <repository-url>
```

Sau đó làm việc trên branch:

```bash
git status
git switch main
git pull --ff-only
git switch -c feature/product-search
git add documents backend
git commit -m "Add product search"
git push -u origin feature/product-search
```

Sau đó mở Pull Request, để CI chạy, nhận review, sửa trên chính branch rồi merge theo quy ước đội nhóm.

### 22.2 Merge và rebase

`merge` tạo một commit nối hai lịch sử hoặc fast-forward; nó giữ đúng lịch sử tích hợp. `rebase` phát lại commit của branch lên base mới, cho lịch sử tuyến tính nhưng làm thay đổi commit hash.

```bash
git switch main
git merge --no-ff feature/product-search
```

```bash
git fetch origin
git rebase origin/main
# sửa conflict
git add <file-da-sua>
git rebase --continue
```

Không rebase branch công khai mà người khác đang dựa vào nếu chưa thống nhất. Sau rebase branch cá nhân đã push, dùng `git push --force-with-lease`, không dùng `--force` mù quáng.

### 22.3 Giải quyết conflict

1. Đọc cả hai phía và hiểu ý định, không chỉ xóa marker.
2. Sửa thành kết quả cuối hợp lệ.
3. Chạy formatter/test.
4. `git add` file đã xử lý.
5. Tiếp tục merge/rebase.

`ours`/`theirs` thay đổi nghĩa tùy merge hay rebase; không chọn máy móc.

### 22.4 Pull Request và code review

PR tốt nên nhỏ, có mô tả “vì sao”, cách test, migration/API breaking change và ảnh/log nếu hữu ích. Reviewer kiểm tra correctness, security, transaction, test, khả năng vận hành và độ dễ hiểu. Review code là kiểm tra thay đổi, không phê phán người viết.

Mô hình `main/develop/feature/*` trong tài liệu 16 ngày là một lựa chọn, không phải chuẩn bắt buộc. Đội có thể dùng trunk-based development với branch ngắn. Điều quan trọng là branch protection, review và CI nhất quán.

---

## 23. CI/CD bằng GitHub Actions

Project đã có `.github/workflows/backend-ci.yml` chạy `verify` trên push/PR. Luồng đầy đủ:

```text
Checkout → Setup Java/cache → Compile → Unit test → Integration test
→ Package → Build/scan image → Push registry → Deploy → Smoke test
```

Ví dụ mở rộng ở mức khái niệm:

```yaml
name: Backend CI
on: [push, pull_request]

jobs:
  verify:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: "21"
          cache: maven
          cache-dependency-path: 01-springboot-jpa/backend/pom.xml
      - run: sh ./mvnw --batch-mode verify
        working-directory: 01-springboot-jpa/backend
      - run: docker build -t mini-order:${{ github.sha }} ./01-springboot-jpa/backend
```

GitHub Actions chạy từ repository root, nên đường dẫn trong YAML phải có `01-springboot-jpa/`. Quy ước đứng ở `backend/` để gõ lệnh local không áp dụng tự động cho CI. Workflow thật tại `.github/workflows/backend-ci.yml` hiện dùng matrix cho hai project JPA/MyBatis; ví dụ trên chỉ minh họa job JPA và bước build image.

Nguyên tắc:

- CI phải tái lập được từ repository sạch.
- Không hard-code secret; dùng secret store và quyền tối thiểu.
- Pin action theo version/commit theo chính sách supply chain của đội.
- Artifact/image phải có version bất biến, ví dụ commit SHA; không chỉ dựa vào `latest`.
- CD production cần environment protection, migration strategy, health/smoke test và rollback/roll-forward.
- Docker build thành công không chứng minh ứng dụng chạy; cần test và kiểm tra khởi động.

---

## 24. Logging, metrics, traces và Actuator

### 24.1 Ba trụ cột observability

- Logs: sự kiện rời rạc có context.
- Metrics: số đo tổng hợp theo thời gian, ví dụ request rate, error rate, latency.
- Traces: đường đi của một request qua nhiều component/service.

Monitoring trả lời “hệ thống có đang khỏe không”; observability giúp điều tra “vì sao nó không khỏe”.

### 24.2 Logging đúng cách

Mức log thường là `TRACE`, `DEBUG`, `INFO`, `WARN`, `ERROR`.

```java
log.info("Order created orderId={} customerId={} requestId={}",
        order.getId(), customerId, requestId);
log.warn("Insufficient stock productId={} requested={} available={}",
        productId, requested, available);
```

Không log password, JWT, refresh token, secret hoặc dữ liệu cá nhân không cần thiết. `ERROR` dành cho lỗi cần điều tra; lỗi người dùng dự kiến thường không cần stack trace mức ERROR. Structured JSON log giúp hệ thống máy đọc; request/correlation ID nối các dòng log.

### 24.3 Metrics và Micrometer

Actuator cung cấp endpoint vận hành; Micrometer là facade metrics mà Spring Boot tích hợp. Khi thêm registry Prometheus, có thể scrape `/actuator/prometheus`.

Golden signals cơ bản:

- latency: request mất bao lâu, xem percentile p50/p95/p99;
- traffic/throughput: request mỗi giây;
- errors: tỷ lệ lỗi;
- saturation: CPU, memory, thread/connection pool gần giới hạn chưa.

Không gắn label có cardinality cao như `userId` hoặc `orderId` vào metric; số series có thể bùng nổ.

### 24.4 Tracing và OpenTelemetry

Trace gồm nhiều span. Trace ID truyền qua ranh giới HTTP/message giúp nối request frontend → API → database/queue. OpenTelemetry chuẩn hóa cách tạo và xuất telemetry; nó không tự thay thế backend lưu trữ/hiển thị.

### 24.5 Health, liveness và readiness

- Liveness: process còn có thể tiếp tục hoạt động không; thất bại có thể restart.
- Readiness: instance có sẵn sàng nhận traffic không; thất bại thì tạm bỏ khỏi load balancer.
- Health chi tiết của dependency không nên public nếu làm lộ thông tin.

Probe phải nhanh, có timeout và không gây tải. Không biến lỗi database tạm thời thành vòng restart vô hạn nếu ứng dụng có thể phục hồi.

---

## 25. System Design, Kubernetes và Cloud đủ dùng Fresher

### 25.1 Thuật ngữ system design

- Latency: thời gian hoàn thành một request.
- Throughput: lượng công việc trong một đơn vị thời gian.
- Availability: xác suất hệ thống phục vụ được.
- Vertical scaling: tăng CPU/RAM một máy.
- Horizontal scaling: tăng số instance.
- Stateless app: instance không giữ session cục bộ bắt buộc, nên request có thể vào instance khác.
- Load balancer: phân phối traffic và bỏ instance unhealthy.

Mô hình phát triển từ project:

```text
Browser
   │ HTTPS
Load Balancer
   ├── Spring Boot instance A
   └── Spring Boot instance B
              │
       PostgreSQL primary
              ├── Redis cache (khi thật sự cần)
              └── Kafka/queue (tác vụ bất đồng bộ)
```

Database thường là stateful bottleneck. Trước khi thêm microservice, hãy đo query, thêm index đúng, giới hạn connection pool và cache có chiến lược. Scale ngang app không tự scale database.

### 25.2 Kubernetes bốn khái niệm

- Pod: đơn vị chạy nhỏ nhất, chứa một hoặc vài container phối hợp chặt.
- Deployment: quản lý replica và rolling update cho workload stateless.
- Service: địa chỉ mạng ổn định/routing tới Pod.
- ConfigMap/Secret: đưa cấu hình vào workload; Secret không tự đảm bảo mã hóa/an toàn nếu cluster cấu hình kém.

Deployment không phải Docker Compose đổi tên. Kubernetes giải quyết scheduling, self-healing, service discovery và rollout trên cluster, đổi lại độ phức tạp vận hành lớn hơn.

Ví dụ khái niệm:

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: mini-order-api
spec:
  replicas: 2
  selector:
    matchLabels: { app: mini-order-api }
  template:
    metadata:
      labels: { app: mini-order-api }
    spec:
      containers:
        - name: app
          image: registry.example/mini-order@sha256:...
          ports:
            - containerPort: 8080
          readinessProbe:
            httpGet: { path: /actuator/health/readiness, port: 8080 }
```

Đây là mẫu học khái niệm, chưa phải manifest production hoàn chỉnh; production còn resource request/limit, security context, secret, network policy, autoscaling và rollout strategy.

### 25.3 Cloud tối thiểu

- VM: máy ảo tự quản hệ điều hành/runtime.
- Managed database: nhà cung cấp vận hành backup/patch/failover phần lớn, nhưng ứng dụng vẫn chịu trách nhiệm schema/query/cost.
- Object storage: lưu file/object, không thay filesystem POSIX hay database quan hệ.
- Container service: chạy image mà giảm công sức quản lý VM/cluster.

Chọn dịch vụ theo yêu cầu, năng lực đội và chi phí; không chọn Kubernetes chỉ để ghi CV.

### 25.4 Checklist vận hành cuối

- [ ] Dùng được Linux command cơ bản và hiểu permission/signal.
- [ ] Làm feature branch, merge/rebase và xử lý conflict an toàn.
- [ ] Giải thích pipeline CI hiện tại và bước CD còn thiếu.
- [ ] Phân biệt log, metric và trace.
- [ ] Phân biệt health, liveness và readiness.
- [ ] Giải thích latency, throughput, availability và hai kiểu scaling.
- [ ] Phân biệt Pod, Deployment và Service.
- [ ] Biết khi nào Compose đủ và khi nào mới cân nhắc orchestration/cloud.
