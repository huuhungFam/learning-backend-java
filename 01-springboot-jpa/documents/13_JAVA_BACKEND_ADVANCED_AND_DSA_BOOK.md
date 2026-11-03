# Java Backend bổ sung: JVM, Concurrency, Redis, Kafka và DSA

Cuốn này gom những phần nằm ngoài lõi trực tiếp của Mini Order Management nhưng có trong lộ trình Java Backend 16 ngày. Đọc sau `01_JAVA_SPRING_BEGINNER_BOOK.md`; không cần nhét tất cả công nghệ vào project chỉ để ghi CV.

## Cách học

Đọc chương 1–5 khi cần hiểu JVM/concurrency; chương 6–10 khi đã hiểu transaction và muốn học hệ thống phân tán. DSA ở chương 11–14 có thể luyện độc lập, mỗi buổi một bài nhỏ. Ví dụ Redis/Kafka là mẫu khái niệm cần dependency, cấu hình và phần triển khai còn thiếu; không thể dán vào source hiện tại rồi chạy ngay.

1. Đọc khái niệm và tự giải thích lại bằng lời đơn giản.
2. Chạy code mẫu nhỏ độc lập trước khi tích hợp Spring.
3. Chỉ thêm Redis/Kafka khi có bài toán và test chứng minh giá trị.
4. DSA mỗi ngày 45–60 phút; tự làm trước khi xem lời giải.
5. Không tuyên bố đã dùng công nghệ trong project nếu mới chỉ học lý thuyết.

## Mục lục

1. JVM và vòng đời chương trình Java
2. Memory, GC và chẩn đoán lỗi
3. Thread và các lỗi concurrency
4. Công cụ concurrency của Java 21
5. Virtual Threads và CompletableFuture
6. Redis và caching
7. Cache invalidation và rate limiting
8. Kafka căn bản
9. Delivery, retry, DLQ và idempotency
10. Monolith, microservices và distributed systems
11. DSA và Big-O
12. Cấu trúc dữ liệu cốt lõi
13. Thuật toán/pattern cốt lõi
14. Lộ trình DSA 16 ngày
15. Câu hỏi phỏng vấn và checklist

---

## 1. JVM và vòng đời chương trình Java

### 1.1 JDK, JRE, JVM và bytecode

- JDK chứa compiler `javac`, tool và runtime để phát triển Java.
- JRE là khái niệm môi trường chạy gồm JVM và thư viện/runtime cần thiết; các bản Java hiện đại thường được phân phối dưới dạng JDK đầy đủ hoặc runtime image tùy biến thay vì bắt buộc một gói JRE độc lập.
- `javac` biên dịch `.java` thành bytecode `.class`.
- JVM tải, kiểm tra và thực thi bytecode.
- JIT compiler chuyển đoạn code chạy nhiều thành machine code tối ưu cho máy hiện tại.

```text
ProductService.java
    │ javac
    ▼
ProductService.class (bytecode)
    │ ClassLoader + verifier
    ▼
JVM interpreter/JIT
    ▼
Machine code chạy trên CPU
```

Java “write once, run anywhere” nhờ cùng bytecode có thể chạy trên JVM phù hợp cho nhiều hệ điều hành. Vẫn phải chú ý native library, filesystem, charset, timezone và architecture của container.

### 1.2 ClassLoader

ClassLoader tìm và nạp class khi cần. Mô hình parent delegation đơn giản:

```text
Bootstrap → Platform → Application ClassLoader
```

Bootstrap tải class lõi của Java; Application ClassLoader tải class và dependency của ứng dụng. Lỗi thường gặp:

- `ClassNotFoundException`: code chủ động tìm class nhưng class không có trên classpath.
- `NoClassDefFoundError`: class từng được biết lúc compile hoặc load trước đó nhưng runtime không thể định nghĩa/tải.
- `NoSuchMethodError`: compile với một version thư viện nhưng runtime lại có version không tương thích.

Dùng Maven để xem xung đột:

```powershell
.\mvnw.cmd dependency:tree
```

### 1.3 Interpreter và JIT

JVM có thể bắt đầu bằng interpreter để khởi động nhanh, thu thập profile rồi JIT compile “hot code”. Do đó benchmark Java cần warm-up và công cụ như JMH; không đo bằng một vòng `System.nanoTime` rồi kết luận.

---

## 2. Memory, GC và chẩn đoán lỗi

### 2.1 Stack, Heap và Metaspace

**Stack** thuộc từng thread, chứa frame của method, biến local và thông tin lời gọi. **Heap** chứa object/array dùng chung giữa thread. **Metaspace** chứa metadata class trong native memory.

```java
void create() {
    long id = 1L;                    // local primitive trong frame
    Product product = new Product(); // reference local; object ở heap
}
```

Đây là mô hình học; JVM có thể tối ưu bằng escape analysis, scalar replacement và register CPU. Không suy diễn quá cứng vị trí vật lý của mọi giá trị.

### 2.2 Object có thể được thu gom khi nào?

Object đủ điều kiện GC khi không còn reachable từ GC roots như thread đang sống, static field cần thiết hoặc JNI reference. “Ra khỏi scope” không đồng nghĩa GC chạy ngay. `System.gc()` chỉ là yêu cầu và thường không nên gọi trong business code.

### 2.3 Garbage Collection

GC tự tìm object không còn dùng và thu hồi memory. Các collector khác nhau tối ưu throughput, latency và heap size khác nhau. Backend developer mới cần hiểu:

- allocation nhiều gây áp lực GC;
- giữ reference không cần thiết gây memory leak logic;
- stop-the-world pause có thể ảnh hưởng latency;
- chọn/tune GC phải dựa vào metric và workload, không copy flag ngẫu nhiên.

### 2.4 Hai lỗi quan trọng

`StackOverflowError` thường do recursion quá sâu/vô hạn:

```java
void recurse() {
    recurse();
}
```

`OutOfMemoryError` có nhiều loại: Java heap, Metaspace, direct buffer hoặc không tạo được native thread. Không chỉ tăng `-Xmx`; cần heap dump, GC log, metric và tìm reference giữ object.

### 2.5 Công cụ chẩn đoán cơ bản

```bash
jcmd <pid> VM.version
jcmd <pid> GC.heap_info
jcmd <pid> Thread.print
jstack <pid>
jmap -histo <pid>
```

Production cần cân nhắc overhead và quyền truy cập. Không chia sẻ heap dump bừa bãi vì có thể chứa token/dữ liệu người dùng.

---

## 3. Thread và các lỗi concurrency

### 3.1 Process, thread, concurrency và parallelism

Process là một chương trình đang chạy với không gian tài nguyên riêng. Thread là luồng thực thi trong process và chia sẻ heap.

- Concurrency: nhiều công việc tiến triển xen kẽ.
- Parallelism: nhiều công việc thực sự chạy cùng lúc trên nhiều core.

Concurrency không tự làm nhanh hơn. Tác vụ CPU-bound bị giới hạn bởi core; tác vụ I/O-bound có thể lợi từ việc không để thread nhàn rỗi chặn toàn hệ thống.

### 3.2 Race condition

```java
class Counter {
    private int value;
    void increment() { value++; }
}
```

`value++` là đọc–tăng–ghi, không atomic. Hai thread có thể đọc cùng giá trị và làm mất một lần tăng.

### 3.3 Visibility, atomicity và ordering

- Visibility: thread này có nhìn thấy ghi của thread kia không?
- Atomicity: thao tác có bị xen giữa không?
- Ordering: compiler/CPU có thể reorder trong giới hạn memory model.

`volatile` cung cấp visibility/order cho biến, nhưng không biến `count++` thành atomic:

```java
private volatile boolean running = true; // phù hợp cờ trạng thái đơn giản
private final AtomicInteger count = new AtomicInteger();
```

### 3.4 synchronized và lock

```java
class Inventory {
    private int stock = 10;

    synchronized boolean take(int quantity) {
        if (quantity <= 0 || stock < quantity) return false;
        stock -= quantity;
        return true;
    }
}
```

`synchronized` đảm bảo mutual exclusion và happens-before quanh cùng monitor. Giữ critical section ngắn, không gọi network chậm trong lock nếu tránh được.

Lock trong một JVM không bảo vệ dữ liệu khi ứng dụng chạy nhiều instance. Invariant database của project phải dùng transaction, constraint, row lock hoặc atomic SQL.

### 3.5 Deadlock

Deadlock xảy ra khi các thread giữ resource và chờ nhau theo vòng:

```text
Thread A giữ Lock 1, chờ Lock 2
Thread B giữ Lock 2, chờ Lock 1
```

Giảm rủi ro bằng thứ tự lock nhất quán, timeout/tryLock phù hợp, critical section ngắn và tránh lock lồng không cần thiết. Project khóa Product theo ID tăng dần vì cùng nguyên tắc.

### 3.6 Concurrent collection

`ConcurrentHashMap` hỗ trợ truy cập đồng thời tốt hơn bọc toàn Map trong một lock lớn. `CopyOnWriteArrayList` tốt khi đọc rất nhiều, ghi rất ít. `BlockingQueue` phù hợp producer–consumer trong một process.

```java
ConcurrentMap<Long, LongAdder> views = new ConcurrentHashMap<>();
views.computeIfAbsent(productId, ignored -> new LongAdder()).increment();
```

Thread-safe collection không làm toàn bộ chuỗi nghiệp vụ trở thành atomic; nhiều thao tác liên tiếp vẫn cần thiết kế đồng bộ.

---

## 4. Công cụ concurrency của Java 21

### 4.1 Thread, Runnable và Callable

```java
Runnable logTask = () -> System.out.println("Không có kết quả trả về");
Callable<BigDecimal> totalTask = () -> calculateTotal();
```

Không tạo thread mới cho từng request thủ công. Dùng executor hoặc cơ chế framework quản lý lifecycle, giới hạn và shutdown.

### 4.2 ExecutorService và Future

```java
ExecutorService pool = Executors.newFixedThreadPool(4);
try {
    Future<BigDecimal> future = pool.submit(this::calculateTotal);
    BigDecimal total = future.get(2, TimeUnit.SECONDS);
} finally {
    pool.shutdown();
}
```

Pool quá lớn có thể tăng context switch, memory và áp lực database connection. Timeout không tự dừng side effect ở hệ thống ngoài; cancellation cần thiết kế cooperative.

### 4.3 Atomic class

```java
AtomicInteger stock = new AtomicInteger(10);
int remaining = stock.updateAndGet(current -> {
    if (current == 0) throw new IllegalStateException("Out of stock");
    return current - 1;
});
```

Atomic class phù hợp state nhỏ trong một process. Nó không thay transaction PostgreSQL và không đảm bảo nhiều field thay đổi cùng nhau.

---

## 5. Virtual Threads và CompletableFuture

### 5.1 Virtual Threads

Virtual thread là thread nhẹ do JVM quản lý, hữu ích cho lượng lớn tác vụ blocking I/O theo phong cách tuần tự.

```java
try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
    List<Future<String>> futures = urls.stream()
            .map(url -> executor.submit(() -> httpGet(url)))
            .toList();
}
```

Virtual thread không làm CPU nhanh hơn, không tăng số connection database và không sửa API ngoài chậm. Vẫn cần semaphore/pool/rate limit cho resource hữu hạn. Tránh giữ monitor `synchronized` qua blocking operation dài; theo dõi pinning trên phiên bản/runtime thực tế.

Spring MVC có thể dùng virtual threads theo cấu hình/runtime phù hợp, nhưng phải load test toàn stack và kiểm tra library tương thích trước khi tuyên bố lợi ích.

### 5.2 CompletableFuture

```java
CompletableFuture<Customer> customerFuture =
        CompletableFuture.supplyAsync(() -> loadCustomer(id), executor);
CompletableFuture<List<Order>> ordersFuture =
        CompletableFuture.supplyAsync(() -> loadOrders(id), executor);

CustomerSummary summary = customerFuture
        .thenCombine(ordersFuture, CustomerSummary::new)
        .orTimeout(2, TimeUnit.SECONDS)
        .exceptionally(error -> fallbackSummary(id))
        .join();
```

Phân biệt:

- `thenApply`: biến đổi giá trị.
- `thenCompose`: nối async operation, tránh future lồng nhau.
- `thenCombine`: gộp hai tác vụ độc lập.
- `allOf`: chờ nhiều future.
- `exceptionally`/`handle`: xử lý lỗi.

Không dùng common pool mù quáng cho tác vụ blocking. Truyền executor có tên, metric, giới hạn và shutdown rõ. Transaction/thread-local context không tự truyền đúng qua async boundary.

### 5.3 Cú pháp Java hiện đại cần nhận biết

`var` chỉ suy luận kiểu của biến local; Java vẫn là static typing và kiểu phải rõ từ vế phải:

```java
var productIds = List.of(1L, 2L, 3L); // List<Long>
// var value = null;                  // không suy luận được
```

Không dùng `var` nếu làm người đọc khó đoán kiểu. Record phù hợp value object/DTO bất biến đơn giản:

```java
record StockCommand(long productId, int quantity) {
    StockCommand {
        if (productId <= 0 || quantity <= 0) {
            throw new IllegalArgumentException("invalid stock command");
        }
    }
}
```

Pattern matching giảm cast lặp:

```java
if (value instanceof String text && !text.isBlank()) {
    System.out.println(text.length());
}

String describe(Object value) {
    return switch (value) {
        case null -> "null";
        case Integer number when number > 0 -> "positive integer";
        case String text -> "text: " + text;
        default -> "other";
    };
}
```

Sealed class/interface giới hạn tập subtype được phép, hữu ích khi domain có tập trường hợp đóng:

```java
sealed interface PaymentResult permits PaymentSuccess, PaymentFailure {}
record PaymentSuccess(String transactionId) implements PaymentResult {}
record PaymentFailure(String reason) implements PaymentResult {}
```

Text block giúp chuỗi nhiều dòng dễ đọc; switch expression trả về giá trị và kiểm tra exhaustiveness tốt hơn switch statement cũ. Những cú pháp này không thay thiết kế domain, test hay benchmark.

---

## 6. Redis và caching

### 6.1 Redis là gì?

Redis là data store in-memory hỗ trợ nhiều cấu trúc dữ liệu. Use case phổ biến: cache, session, rate limit, counter và coordination có giới hạn. Redis nhanh nhưng vẫn là dependency mạng có thể lỗi; không coi nó như một `HashMap` không bao giờ hỏng.

Trong Java, Jedis và Lettuce là hai client phổ biến; Spring Data Redis cung cấp abstraction/template và Spring Cache integration. Spring Boot thường chọn Lettuce khi dùng starter mặc định. Cần phân biệt: native `StatefulRedisConnection` của Lettuce có thể được chia sẻ an toàn theo tài liệu client, nhưng `RedisConnection`/`LettuceConnection` của Spring Data không thread-safe và không được chia sẻ thủ công giữa nhiều thread, đặc biệt với transaction, pipeline hoặc lệnh blocking. Thông thường hãy lấy connection qua factory/template thay vì giữ một connection mutable trong singleton Service. Không trộn API client cấp thấp với cache abstraction nếu chưa xác định rõ lớp nào chịu trách nhiệm serialize, TTL và error handling.

Khái niệm:

- key-value: key định danh dữ liệu;
- TTL: thời gian key tồn tại;
- cache hit: tìm thấy trong cache;
- cache miss: phải lấy từ nguồn thật;
- eviction: Redis loại key khi đạt giới hạn memory theo policy;
- expiration: key hết TTL.

### 6.2 Cache-aside

```text
Request
  │
  ├─ GET cache key ─ hit ─→ trả dữ liệu
  │
  └─ miss → đọc PostgreSQL → ghi cache có TTL → trả dữ liệu
```

Pseudo-code:

```java
ProductResponse getProduct(long id) {
    String key = "product:v1:" + id;
    ProductResponse cached = cache.get(key);
    if (cached != null) return cached;

    ProductResponse product = loadFromDatabase(id);
    cache.set(key, product, Duration.ofMinutes(10));
    return product;
}
```

Database là source of truth. Cache miss không phải lỗi. Nếu Redis hỏng, chính sách fallback phải rõ: bypass cache cho read hay fail closed với rate limit/security-sensitive data.

### 6.3 Spring Cache

```java
@Cacheable(cacheNames = "products", key = "#id")
@Transactional(readOnly = true)
public ProductResponse getById(Long id) {
    return mapper.toResponse(findActiveProduct(id));
}

@CacheEvict(cacheNames = "products", key = "#id")
@Transactional
public ProductResponse update(Long id, ProductRequest request) {
    // update database
}
```

`@Cacheable` thường hoạt động qua proxy giống `@Transactional`; self-invocation có thể bỏ qua advice. Kiểm tra thứ tự transaction/cache: không publish dữ liệu chưa commit. Có thể evict sau commit bằng transaction event hoặc pattern phù hợp.

### 6.4 Thiết kế key và TTL

Key nên có namespace và version:

```text
mini-order:product:v1:42
mini-order:products-by-category:v2:10:page:1:size:20
```

TTL cân bằng freshness, tải DB và memory. Thêm jitter ngẫu nhiên để nhiều key không hết hạn cùng lúc. Không cache dữ liệu theo permission bằng key thiếu user/tenant vì có thể rò rỉ dữ liệu.

---

## 7. Cache invalidation và rate limiting

### 7.1 Invalidation

Các chiến lược:

- TTL-only: đơn giản nhưng stale đến khi hết hạn.
- Evict-on-write: xóa key liên quan sau cập nhật.
- Write-through: ghi cache cùng luồng ghi source; phức tạp khi một bên lỗi.
- Event-driven invalidation: service publish event sau commit; cần xử lý delay/retry/idempotency.

Danh sách/phân trang khó invalidate hơn cache một item. Đừng cache mọi query combination. Đo hit ratio, latency và invalidation bug trước khi mở rộng.

### 7.2 Cache stampede

Khi key nóng hết hạn, nhiều request cùng đọc DB. Hướng giảm:

- TTL jitter;
- single-flight/lock ngắn có timeout;
- refresh-ahead;
- stale-while-revalidate nếu business cho phép.

Lock cache sai có thể biến cache thành bottleneck hoặc deadlock phân tán; luôn có TTL và fallback.

### 7.3 Rate limiting

Fixed window đếm request trong một cửa sổ nhưng có burst ở biên. Sliding window chính xác hơn nhưng tốn tài nguyên. Token bucket cho phép burst có kiểm soát.

Redis pseudo-command cho fixed window:

```text
key = rate:login:<ip>:<minute>
INCR key
EXPIRE key 60 (chỉ khi key mới)
nếu count > limit → HTTP 429
```

Hai lệnh phải atomic bằng Lua/transaction/command thích hợp để tránh key không có TTL. Rate limit theo IP có thể ảnh hưởng user chung NAT; login nên kết hợp account/IP/device, chống enumeration và có chính sách security rõ.

---

## 8. Kafka căn bản

### 8.1 Thành phần

- Broker: server Kafka lưu và phục vụ record.
- Topic: luồng/sổ ghi sự kiện theo tên.
- Partition: topic chia thành các log có thứ tự riêng.
- Producer: gửi record.
- Consumer: đọc record.
- Offset: vị trí record trong partition.
- Consumer group: các consumer chia partition để xử lý song song.

Kafka chỉ đảm bảo thứ tự trong một partition, không phải toàn topic. Chọn message key như `orderId` để event cùng order vào cùng partition khi cần thứ tự.

### 8.2 Event trong bài toán order

```java
public record OrderCreatedEvent(
        UUID eventId,
        Long orderId,
        Long customerId,
        Instant occurredAt,
        int schemaVersion
) {}
```

```text
Order API → commit PostgreSQL → OrderCreated event
          → Kafka topic orders.events
          → Notification consumer → gửi email
```

Không gửi toàn Entity JPA. Event là contract cần version, dữ liệu tối thiểu và quy tắc tương thích.

### 8.3 Producer/consumer Spring ở mức khái niệm

```java
kafkaTemplate.send("orders.events", orderId.toString(), event);

@KafkaListener(topics = "orders.events", groupId = "notification-service")
public void handle(OrderCreatedEvent event) {
    notificationService.sendOrderConfirmation(event);
}
```

Đoạn code ngắn che nhiều quyết định: serialization, auth/TLS, retry, offset commit, duplicate, schema evolution và observability. Không gọi `send` rồi coi là transaction cùng database.

---

## 9. Delivery, retry, DLQ và idempotency

### 9.1 At-most-once, at-least-once, exactly-once

- At-most-once: có thể mất nhưng không xử lý lặp.
- At-least-once: không muốn mất, nhưng consumer có thể nhận lặp.
- Exactly-once end-to-end rất khó khi có database/email/API ngoài; Kafka transaction chỉ giải quyết phạm vi nhất định.

Thiết kế thực dụng thường là at-least-once + consumer idempotent.

### 9.2 Consumer idempotent

```sql
CREATE TABLE processed_events (
    consumer_name VARCHAR(100) NOT NULL,
    event_id UUID NOT NULL,
    processed_at TIMESTAMP NOT NULL,
    PRIMARY KEY (consumer_name, event_id)
);
```

Consumer chèn `event_id` và thay đổi nghiệp vụ trong cùng transaction database. Nếu unique conflict, event đã xử lý và có thể bỏ qua. Với email/API ngoài, cần idempotency key hoặc outbox công việc riêng; database transaction không rollback email đã gửi.

### 9.3 Retry và DLQ

Retry phù hợp lỗi tạm thời như timeout/503, không phù hợp validation/schema sai. Dùng exponential backoff + jitter và giới hạn số lần. Retry vô hạn làm nghẽn partition.

Dead Letter Topic/Queue giữ message không xử lý được sau chính sách retry để điều tra/replay có kiểm soát. DLQ không phải thùng rác: cần alert, dashboard, metadata lỗi và runbook.

### 9.4 Transactional Outbox

Lỗi dual write:

```text
DB commit thành công, Kafka send thất bại → mất event
Kafka send thành công, DB rollback → event ma
```

Outbox ghi order và event vào cùng transaction PostgreSQL. Worker/CDC publish outbox ra Kafka rồi đánh dấu. Vẫn có thể publish lặp, nên consumer vẫn idempotent.

```sql
CREATE TABLE outbox_events (
    id UUID PRIMARY KEY,
    aggregate_type VARCHAR(100) NOT NULL,
    aggregate_id VARCHAR(100) NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    payload JSONB NOT NULL,
    created_at TIMESTAMP NOT NULL,
    published_at TIMESTAMP NULL
);
```

---

## 10. Monolith, microservices và distributed systems

### 10.1 Ba kiểu tổ chức

- Monolith: triển khai một đơn vị; đơn giản vận hành và transaction nội bộ.
- Modular monolith: vẫn deploy một đơn vị nhưng module/ràng buộc rõ.
- Microservices: service deploy độc lập, sở hữu dữ liệu và giao tiếp qua network/message.

Mini Order Management nên là monolith có module rõ. Tách sớm sẽ thêm network failure, eventual consistency, observability, CI/CD và chi phí vận hành trước khi có nhu cầu scale/team independence.

### 10.2 Sync và async communication

HTTP sync đơn giản khi caller cần kết quả ngay nhưng tạo temporal coupling. Message async tách thời điểm xử lý và hấp thụ burst, đổi lại eventual consistency và debug khó hơn.

### 10.3 Timeout, retry và circuit breaker

Mọi network call cần timeout. Retry phải có giới hạn, backoff, jitter và chỉ áp dụng thao tác idempotent/an toàn. Circuit breaker tạm ngừng gọi dependency đang lỗi để fail fast và cho nó phục hồi.

```text
Closed --nhiều lỗi--> Open --sau thời gian--> Half-open
Half-open --thành công--> Closed
Half-open --thất bại--> Open
```

Circuit breaker không sửa dependency; fallback phải có ý nghĩa nghiệp vụ và không che lỗi dữ liệu.

### 10.4 Distributed transaction và eventual consistency

Không có một `@Transactional` bao trùm PostgreSQL của nhiều service và email/Kafka theo cách đơn giản. Saga chia quy trình thành transaction cục bộ và hành động bù. Compensation không phải “undo” hoàn hảo; phải idempotent và xử lý trường hợp bù cũng thất bại.

Ví dụ đặt hàng:

```text
Create order → reserve stock → request payment → confirm order
                         lỗi payment → release stock → cancel order
```

### 10.5 Những ngộ nhận cần tránh

- Microservices không mặc định nhanh hoặc dễ scale hơn.
- Kafka không thay database nghiệp vụ.
- Redis không phải nguồn sự thật mặc định.
- Retry có thể nhân tải và gây retry storm.
- “Exactly once” không miễn việc thiết kế idempotency.
- Distributed lock không phải lựa chọn đầu tiên cho mọi race condition.

---

## 11. DSA và Big-O

### 11.1 Vì sao backend cần DSA?

DSA giúp chọn cấu trúc dữ liệu, phân tích chi phí và xử lý phỏng vấn. Công việc thường ngày vẫn cần database, framework và system design; không đánh đồng giải nhiều bài với viết backend production tốt.

### 11.2 Big-O

| Độ phức tạp | Ví dụ |
|---|---|
| O(1) | truy cập array theo index, HashMap trung bình |
| O(log n) | binary search, thao tác heap/tree cân bằng |
| O(n) | duyệt một lần |
| O(n log n) | sort so sánh tốt |
| O(n²) | hai vòng lặp phụ thuộc |
| O(2ⁿ), O(n!) | brute force tổ hợp/hoán vị |

Phân tích cả time và space. Bỏ hằng số trong Big-O nhưng đừng bỏ qua thực tế: O(n) với allocation lớn có thể chậm hơn O(n log n) tối ưu cho dữ liệu nhỏ.

### 11.3 Cách giải bài

1. Nói rõ input/output, constraint và edge case.
2. Đưa brute force đúng trước.
3. Tìm phần lặp lại hoặc invariant để tối ưu.
4. Chọn data structure.
5. Nói time/space complexity.
6. Test bằng rỗng, một phần tử, trùng, âm, overflow và dữ liệu lớn.

---

## 12. Cấu trúc dữ liệu cốt lõi

### 12.1 Array và String

```java
static int max(int[] values) {
    if (values.length == 0) throw new IllegalArgumentException("empty");
    int result = values[0];
    for (int value : values) result = Math.max(result, value);
    return result;
}
```

Array: index O(1), tìm tuyến tính O(n). String immutable; khi xây chuỗi trong vòng lặp dùng `StringBuilder`.

### 12.2 HashMap và HashSet

Bài two-sum O(n):

```java
static int[] twoSum(int[] nums, int target) {
    Map<Long, Integer> indexByValue = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        long complement = (long) target - nums[i];
        if (indexByValue.containsKey(complement)) {
            return new int[]{indexByValue.get(complement), i};
        }
        indexByValue.put((long) nums[i], i);
    }
    return new int[0];
}
```

### 12.3 Stack và Queue

```java
Deque<Character> stack = new ArrayDeque<>();
stack.push('(');
char top = stack.pop();

Queue<Long> queue = new ArrayDeque<>();
queue.offer(1L);
Long first = queue.poll();
```

Stack dùng cho ngoặc, DFS iterative, undo. Queue dùng BFS, scheduling. Ưu tiên `ArrayDeque`, không dùng class `Stack` cũ cho code mới.

### 12.4 Linked List

```java
class Node {
    int value;
    Node next;
    Node(int value) { this.value = value; }
}

static Node reverse(Node head) {
    Node previous = null;
    Node current = head;
    while (current != null) {
        Node next = current.next;
        current.next = previous;
        previous = current;
        current = next;
    }
    return previous;
}
```

Reverse dùng O(n) time, O(1) extra space.

### 12.5 Tree, BST và Heap

Binary tree mỗi node tối đa hai child. BST có quy tắc key trái nhỏ hơn, phải lớn hơn theo convention; nếu không cân bằng có thể suy giảm thành O(n). Heap chỉ bảo đảm phần tử ưu tiên ở root, không sắp toàn bộ.

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
```

Heap phù hợp top-k, kth-largest và scheduler.

---

## 13. Thuật toán và pattern cốt lõi

### 13.1 Binary Search

Chỉ dùng khi miền tìm kiếm có tính đơn điệu hoặc array đã sắp xếp.

```java
static int binarySearch(int[] values, int target) {
    int left = 0, right = values.length - 1;
    while (left <= right) {
        int middle = left + (right - left) / 2;
        if (values[middle] == target) return middle;
        if (values[middle] < target) left = middle + 1;
        else right = middle - 1;
    }
    return -1;
}
```

Time O(log n), space O(1).

### 13.2 Sorting

Nắm mục tiêu thay vì học thuộc mọi implementation:

- insertion sort O(n²), tốt cho đoạn nhỏ/gần có thứ tự;
- merge sort O(n log n), cần extra space, stable;
- quicksort trung bình O(n log n), worst O(n²) nếu pivot kém;
- Java `Arrays.sort`/`List.sort` đã tối ưu theo kiểu dữ liệu; dùng library trong production trừ khi bài học yêu cầu tự cài.

### 13.3 Recursion

Mỗi recursion cần base case và tiến gần base case:

```java
static long factorial(int n) {
    if (n < 0 || n > 20) throw new IllegalArgumentException("long chỉ chứa được 0! đến 20!");
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}
```

Recursion sâu có thể StackOverflow; tree/graph lớn nên cân nhắc iterative.

### 13.4 DFS và BFS

DFS dùng recursion/stack, đi sâu trước. BFS dùng queue, tìm đường ngắn nhất theo số cạnh trong graph không trọng số.

```java
static void bfs(Map<Integer, List<Integer>> graph, int start) {
    Set<Integer> visited = new HashSet<>();
    Queue<Integer> queue = new ArrayDeque<>();
    visited.add(start);
    queue.offer(start);

    while (!queue.isEmpty()) {
        int node = queue.poll();
        for (int neighbor : graph.getOrDefault(node, List.of())) {
            if (visited.add(neighbor)) queue.offer(neighbor);
        }
    }
}
```

Luôn có `visited` với graph có cycle.

### 13.5 Sliding Window

Tìm tổng lớn nhất của `k` phần tử liên tiếp O(n):

```java
static long maxWindowSum(int[] nums, int k) {
    if (k <= 0 || k > nums.length) throw new IllegalArgumentException();
    long window = 0;
    for (int i = 0; i < k; i++) window += nums[i];
    long best = window;
    for (int right = k; right < nums.length; right++) {
        window += (long) nums[right] - nums[right - k];
        best = Math.max(best, window);
    }
    return best;
}
```

### 13.6 Two Pointers

Array đã sort, tìm cặp có tổng target:

```java
int left = 0, right = nums.length - 1;
while (left < right) {
    long sum = (long) nums[left] + nums[right];
    if (sum == target) return true;
    if (sum < target) left++;
    else right--;
}
```

### 13.7 Prefix Sum

```java
long[] prefix = new long[nums.length + 1];
for (int i = 0; i < nums.length; i++) {
    prefix[i + 1] = prefix[i] + nums[i];
}
long rangeSum = prefix[right + 1] - prefix[left];
```

Tiền xử lý O(n), mỗi range query O(1). Dùng `long` nếu tổng có thể vượt `int`.

---

## 14. Lộ trình DSA 16 ngày

Mục tiêu tham khảo là khoảng 4–5 bài/ngày trong 16 ngày, tổng 64–80 lượt giải gồm cả bài làm lại. Người mới có thể học chậm hơn; chất lượng giải thích quan trọng hơn số lượng.

| Ngày | Chủ đề | Bài bắt buộc tự cài |
|---:|---|---|
| 1 | Big-O, Array, String | max/min, reverse, frequency |
| 2 | HashMap, HashSet | two-sum, duplicate, group count |
| 3 | Stack, Queue | valid parentheses, queue simulation |
| 4 | Linked List | reverse, middle, cycle |
| 5 | Binary Search | exact search, first/last position |
| 6 | Sorting | merge two sorted arrays, interval sort |
| 7 | Recursion | factorial, subsets/backtracking nhỏ |
| 8 | Tree | preorder/inorder/postorder |
| 9 | BST | search, insert, validate |
| 10 | DFS | connected components/islands |
| 11 | BFS | level order, shortest unweighted path |
| 12 | Heap | kth largest, top-k frequent |
| 13 | Sliding Window | max sum, longest valid window |
| 14 | Two Pointers | pair sum, palindrome, remove duplicates |
| 15 | Prefix Sum | range sum, subarray sum |
| 16 | Tổng ôn | làm lại bài sai không xem đáp án |

Mỗi bài ghi lại:

```text
Ý tưởng brute force:
Điểm lặp/chậm:
Data structure/pattern chọn:
Invariant:
Time complexity:
Space complexity:
Edge cases đã test:
```

---

## 15. Câu hỏi phỏng vấn và checklist

### JVM và concurrency

1. JDK, JRE/JVM và bytecode khác nhau thế nào?
2. ClassLoader làm gì? Vì sao có `NoSuchMethodError`?
3. Stack, Heap, Metaspace giữ gì?
4. Object khi nào đủ điều kiện GC?
5. StackOverflow khác OutOfMemory thế nào?
6. Race condition, visibility và atomicity khác nhau ra sao?
7. `volatile`, `synchronized`, `AtomicInteger` dùng khi nào?
8. Deadlock hình thành bởi điều kiện nào và giảm bằng cách nào?
9. ExecutorService tốt hơn tạo Thread thủ công ra sao?
10. Virtual thread giúp workload nào và không giúp gì?
11. Vì sao lock trong Java không bảo vệ hai instance backend?

### Redis/Kafka/distributed

1. Cache-aside hoạt động thế nào khi hit, miss và Redis lỗi?
2. TTL và invalidation trade-off gì?
3. Cache stampede là gì?
4. Rate limiter fixed window có lỗi biên thế nào?
5. Kafka topic, partition, offset, consumer group là gì?
6. Kafka bảo đảm thứ tự ở phạm vi nào?
7. Vì sao at-least-once cần consumer idempotent?
8. Retry message nào; message nào phải DLQ ngay?
9. Dual write DB + Kafka gây lỗi gì? Outbox xử lý thế nào?
10. Khi nào monolith tốt hơn microservices?
11. Timeout, retry, circuit breaker phối hợp ra sao?
12. Eventual consistency ảnh hưởng API/UX thế nào?

### Checklist hoàn thành cuốn bổ sung

- [ ] Vẽ được đường `.java → bytecode → ClassLoader → JVM/JIT`.
- [ ] Giải thích Stack/Heap/Metaspace/GC và hai lỗi memory chính.
- [ ] Tự tái hiện và sửa một race condition.
- [ ] Dùng ExecutorService, Future, CompletableFuture và virtual thread đúng ngữ cảnh.
- [ ] Thiết kế cache key, TTL, invalidation và fallback.
- [ ] Giải thích Kafka partition/group/offset và consumer idempotent.
- [ ] Vẽ transactional outbox và retry/DLQ.
- [ ] So sánh monolith, modular monolith và microservices bằng trade-off.
- [ ] Tự cài các cấu trúc/pattern DSA trong lộ trình.
- [ ] Làm lại được bài sai và nói time/space complexity không nhìn đáp án.

### Câu nhớ cuối

> JVM và concurrency giúp bạn hiểu chương trình đang chạy; Redis và Kafka giúp bạn hiểu hệ thống khi vượt khỏi một process; DSA giúp bạn chọn cách xử lý dữ liệu. Học theo vấn đề và trade-off, không học như danh sách từ khóa để nhét vào CV.
