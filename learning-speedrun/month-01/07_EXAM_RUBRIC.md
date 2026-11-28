# Rubric bài thi cuối 100 điểm

Đây là thước đo nội bộ cho phạm vi đã học. Không dùng điểm để hứa chắc một công ty sẽ tuyển.

## Chấm từng nhóm

| Nhóm | Điểm | Cách chia điểm | Tối thiểu để xét sẵn sàng |
| --- | --- | --- | --- |
| Java | 15 | Kết quả/contract 7, case lỗi 4, cấu trúc/độ phức tạp 4 | 8 |
| SQL và DB | 20 | Tổng hợp nhiều trạng thái/ngày gần nhất, giữ 0 đơn/không đếm trùng 8, filter/count/page 5, thiết kế 4, index/plan 3 | 12 |
| HTTP và mạng | 10 | Xác định tầng 4, bước kiểm 4, đọc giới hạn bằng chứng 2 | 5 |
| API MyBatis | 30 | Contract/validation 7, query/mapping 9, quyền 6, response/page 5, giữ behavior cũ 3 | 18 |
| Test và debug | 15 | Assertion bắt lỗi thật 6, fixture/case lỗi 4, chạy và phân tích 5 | 8 |
| Bảo vệ/JPA/Git | 10 | Giải thích cơ chế 4, so JPA 3, diff/README/tái hiện 3 | 5 |

Phần D của đề có 45 điểm: API 30 và test/debug 15. Phần E có 10 điểm. Không cộng test/debug lần thứ hai khi hỏi bảo vệ.

Riêng 8 điểm query B1: giữ mọi customer và giá trị 0/NULL đúng 2 điểm; đếm tổng đơn và đơn DELIVERED không nhân bản 3 điểm; tổng tiền snapshot đúng 2 điểm; ngày DELIVERED gần nhất đúng 1 điểm. Chấm theo biến thể fixture đã chốt, không học thuộc số của lab.

Cho điểm từng tiêu chí theo bằng chứng: đủ thì đủ điểm, đúng một phần thì chỉ cho phần đã chứng minh. Nêu lỗi cụ thể và case bị ảnh hưởng; không cho điểm từ số file, số test hoặc câu nói “em hiểu”.

## Điều kiện xét sẵn sàng ứng tuyển

Đồng thời cần:

- Tổng ít nhất 75/100 và đạt tối thiểu từng nhóm ở bảng.
- Feature build/chạy được trong môi trường test đã chốt; có test do người học viết, gồm thành công và thất bại.
- Người học giải thích được logic chính của code, SQL và quyền.
- Có bằng chứng độc lập cho A, query B1/B2 và D: tự chọn logic, tự viết; được tra cú pháp/API. Nếu AI đã gợi hướng giải hoặc viết hộ phần tương ứng, chưa đủ điều kiện sẵn sàng dù điểm luyện cao; kiểm lại bằng biến thể mới.
- Không còn lỗi nghiêm trọng làm lộ dữ liệu do bỏ kiểm quyền/ownership liên quan contract, ghép raw input thành SQL hoặc làm sai dữ liệu được yêu cầu bảo vệ.
- Có README đủ để chạy lại và bằng chứng phân biệt phần tự làm với phần có hỗ trợ.

Một lỗi nghiêm trọng không bị che bằng điểm tổng. Cho sửa và thi lại bằng case/biến thể mới; ghi kết quả lần đầu và lần sau.

## Kết luận theo bằng chứng

| Kết quả | Kết luận nội bộ |
| --- | --- |
| >=75 và đủ mọi điều kiện | Sẵn sàng thử ứng tuyển nhóm JD fresher phù hợp, tiếp tục ôn |
| 60–74, hoặc >=75 nhưng hụt một nhóm | Gần mục tiêu; giao bài bù cụ thể rồi đánh giá lại |
| <60 hoặc phần code chính chưa tự làm được | Cần củng cố nền/task trước khi dùng project chứng minh khả năng |
| Chưa chạy/chưa nộp đủ phần hoặc còn thiếu kiểm tra độc lập bắt buộc | Chưa đủ bằng chứng để kết luận |

Nếu Docker chưa hoạt động, không ghi đã kiểm lock/optimizer PostgreSQL. Bài SQL logic có thể kiểm bằng DB được chốt; phần PostgreSQL chưa làm phải ghi là hạn chế, ảnh hưởng các JD đòi hỏi kỹ năng đó. Điểm câu trả lời lý thuyết không biến thành bằng chứng chạy thực tế.

## Mẫu kết quả chỉ điền sau khi thi

```text
Ngày/giờ và thời lượng thực:
Branch, commit nền, đặc tả biến thể:
JDK, DB và môi trường đã dùng:
Java /15:
SQL-DB /20:
Network /10:
API /30:
Test-debug /15:
Defense-JPA-Git /10:
Tổng /100:
Tối thiểu từng nhóm đạt/chưa đạt:
Lỗi nghiêm trọng còn lại:
Bằng chứng AI trực tiếp kiểm / người học cung cấp:
Hỗ trợ và tài liệu đã dùng:
A / B1 / B2 / D: độc lập hoặc còn cần kiểm lại:
Nội dung chưa xác minh:
Kết luận và phạm vi JD phù hợp:
Bài bù và biến thể kiểm lại:
```

Không điền điểm vào STATE khi chưa thi. Ghi kết quả ở work/final-exam/README.md khi đã có bài thật, rồi cập nhật checkpoint theo yêu cầu lưu.
