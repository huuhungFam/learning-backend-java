# Quan sát ứng dụng từ một yêu cầu

Khi người dùng báo “lúc được lúc không”, cần biết **lỗi nào, xảy ra bao nhiêu lần và ở bước nào**. [API mẫu](../walkthroughs/S17.md#setup) không nối DB.

```text
Yêu cầu → API ─┬→ log chứa mã truy vết
               └→ Micrometer đếm lượt → Actuator công bố số đo
                                              ↑ lấy mẫu
                                          Prometheus
                                              ↑ truy vấn
                                            Grafana
```

| Muốn biết gì? | Xem ở đâu? |
| --- | --- |
| Yêu cầu nào lỗi, đã đi qua bước nào? | Lọc log theo trace ID |
| Tiến trình hiện đếm được bao nhiêu lượt? | Đọc số đo qua Actuator |
| Lỗi tăng từ lúc nào? Có lấy được mẫu không? | Truy vấn lịch sử ở Prometheus |
| Muốn xem hai tín hiệu cạnh nhau? | Tạo hai ô trên bảng Grafana |

<a id="s17-l01"></a>
## Nhật ký sự kiện (log)

Mỗi dòng ghi một việc tại một thời điểm. Hai yêu cầu có thể chạy xen nhau. Hãy nhóm theo mã theo dõi (trace ID) thay vì đoán các dòng gần nhau thuộc cùng một yêu cầu.

```text
trace=a phase=start
trace=b phase=start
trace=a phase=end result=error
trace=b phase=end result=ok
```

Lỗi thuộc a. Cần xem các bước của a trước khi kết luận nguyên nhân. Chỉ ghi loại thao tác và thông tin phục vụ chẩn đoán. Loại mật khẩu, cookie, token và nội dung phiếu khỏi log.

<a id="s17-l02"></a>
## Tình trạng và số đo (metrics)

Spring Boot Actuator cung cấp các đường dẫn kiểm tra ứng dụng. `health` phản ánh các thành phần được cấu hình theo dõi. Một chức năng riêng vẫn có thể lỗi khi health báo UP.

Bộ đếm (counter) của Micrometer tăng sau mỗi sự kiện và có thể về 0 khi ứng dụng khởi động lại. Nếu ok tăng từ 20 lên 28, error từ 4 lên 6, tỷ lệ lỗi trong khoảng đó là 2/(8+2) = 20%. Không có lượt gọi thì chưa tính được tỷ lệ.

Mỗi tổ hợp nhãn tạo chuỗi số liệu riêng. Dùng nhãn ít giá trị như ok/error. Hàng triệu ID phiếu sẽ sinh quá nhiều chuỗi. Tra một ID cụ thể trong log đã lọc dữ liệu nhạy cảm.

<a id="s17-l03"></a>
## Prometheus lấy mẫu

Cứ 5 giây, Prometheus trong lab gọi `/actuator/prometheus` để đọc và lưu số liệu theo thời gian. Mỗi lần đọc gọi là một scrape. `up=1` nghĩa là vừa thu thập thành công. `up=0` có thể do API dừng, sai địa chỉ hoặc hết thời gian đợi.

Ví dụ lỗi xuất hiện rồi hết giữa hai lần đọc. Bộ đếm lỗi vẫn tăng nếu tiến trình còn chạy, còn phép đo tức thời có thể bỏ lỡ sự cố. Với dữ liệu có lần khởi động lại, dùng hàm như `rate` cho counter thay vì trừ thẳng hai đầu.

<a id="s17-l04"></a>
## Grafana hiển thị số liệu

Mỗi ô (panel) trả lời một câu hỏi. Ví dụ `up=1` cho biết thu được mẫu, dù số lỗi vừa tăng từ 14 lên 15. Nếu đường đếm lỗi nằm ngang ở 15, không có lỗi mới trong khoảng đó khi tiến trình vẫn chạy và mẫu liên tục.

Nếu ô trống, kiểm tra nhãn đã xuất hiện chưa, bộ lọc có đúng không và nguồn dữ liệu còn kết nối không.

<details><summary>Đọc thêm · Tính tốc độ</summary>

`rate(lab_calls_total[1m])` ước tính số lần tăng mỗi giây trong phút gần nhất. Cần ít nhất hai mẫu của chuỗi.

</details>

<a id="s17-l05"></a>
## Truy vết (tracing)

Trace là toàn bộ hành trình một yêu cầu. Span là một thao tác có điểm đầu và cuối bên trong hành trình. Ví dụ một yêu cầu có span HTTP là cha, span lookup là con. Chúng có cùng trace ID, khác span ID. Thuộc tính parent của lookup trỏ tới ID span HTTP.

Micrometer Tracing tạo span và ghi ID cho mọi yêu cầu trong lab. Muốn biết bước nào chậm cần thêm thời lượng. Muốn theo dấu qua nhiều dịch vụ cần truyền ngữ cảnh truy vết sang bên nhận.

Đọc thêm [Spring Boot Actuator](https://docs.spring.io/spring-boot/reference/actuator/endpoints.html), [tracing](https://docs.spring.io/spring-boot/reference/actuator/tracing.html), [Prometheus](https://prometheus.io/docs/prometheus/latest/getting_started/) và [Grafana](https://grafana.com/docs/grafana/latest/datasources/prometheus/configure/).
