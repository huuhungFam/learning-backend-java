# Nền browser: nhìn thấy dữ liệu và tương tác

<a id="html"></a>
## HTML mô tả ý nghĩa

HTML nói phần nào là tiêu đề, nội dung, nút, liên kết hoặc ô nhập. Dùng button cho hành động và a cho điều hướng giúp browser/bàn phím/công cụ hỗ trợ hiểu đúng. Một div có sự kiện click không tự có toàn bộ hành vi của button.

```html
<form id="reading-form">
  <label for="reading-title">Title</label>
  <input id="reading-title" name="title" required maxlength="120">
  <button type="submit">Save</button>
  <p id="message" aria-live="polite"></p>
</form>
```

Label gắn với input qua for/id; aria-live giúp thay đổi thông báo có thể được công cụ hỗ trợ nhận biết. Validation browser hữu ích nhưng request có thể gửi bằng công cụ khác, nên server vẫn kiểm input.

<a id="css"></a>
## CSS quyết định trình bày

Box model gồm content, padding, border, margin. `box-sizing: border-box` làm width dễ dự đoán hơn vì tính cả padding/border. Cascade và specificity quyết định rule nào thắng; đừng thêm `!important` liên tục trước khi xem rule thật trong DevTools.

Flexbox phù hợp sắp theo một chiều, Grid phù hợp bố cục hai chiều. Responsive nghĩa giao diện vẫn dùng được ở kích thước khác, không chỉ thu nhỏ font. Kiểm focus bàn phím, tương phản và thông báo lỗi; màu đỏ một mình chưa đủ giải thích lỗi cho mọi người.

<a id="js-data"></a>
## JavaScript khác Java

JavaScript chạy trong browser/Node và có hệ kiểu khác Java. `const` ngăn gán lại tên biến nhưng không tự đóng băng object. Array/object có thể được nhiều reference cùng trỏ tới. `===` tránh nhiều phép chuyển kiểu ngầm của `==`.

Hàm nhận input, trả output giống ý tưởng đã học, nhưng closure có thể giữ biến từ phạm vi ngoài. Module dùng import/export để chia code. Hãy học qua một hàm lọc dữ liệu trước khi gắn vào DOM.

```javascript
const items = [{title: 'Java', done: false}, {title: 'SQL', done: true}];
const pending = items.filter(item => !item.done).map(item => item.title);
console.log(pending); // ['Java']
```

filter/map trả array mới, nhưng object bên trong không tự được sao chép sâu. Sửa một object chia sẻ vẫn có thể ảnh hưởng dữ liệu gốc.

<a id="dom"></a>
## DOM và event

DOM là mô hình tài liệu browser tạo ra. JavaScript đọc input, xử lý event và thay text. Với form, event submit thường cần `preventDefault()` khi ứng dụng tự gửi request; nếu không browser có thể điều hướng/reload theo hành vi form.

Đặt thông báo bằng textContent khi nội dung là text. Gán input người dùng vào innerHTML có thể tạo XSS. Không sửa HTML bằng cách nối chuỗi chứa dữ liệu không tin cậy chỉ để hiển thị tên người dùng.

<a id="async"></a>
## Promise, async/await và fetch

```javascript
async function loadItems() {
  const response = await fetch('/api/reading-items');
  if (!response.ok) throw new Error(`HTTP ${response.status}`);
  return await response.json();
}
```

Đây là hàm minh họa cần server có endpoint tương ứng, không phải API của bộ tài liệu. fetch không tự reject với mọi HTTP 400/500; phải kiểm status/ok. `await` giúp viết luồng bất đồng bộ dễ đọc, không làm browser chặn mọi hoạt động như vòng lặp đồng bộ dài.

Một màn hình có ít nhất loading, có dữ liệu, rỗng và lỗi. Nếu người dùng tìm “ja” rồi “java”, request đầu có thể về sau request thứ hai; thứ tự gửi không bảo đảm thứ tự nhận. Cần hủy request cũ hoặc kiểm lần tìm hiện tại trước khi cập nhật state.

<a id="browser-state"></a>
## Lưu trạng thái đúng mục đích

Local/session storage là nơi ứng dụng lưu dữ liệu browser, không phải database chung nhiều người. Xóa cache trình duyệt có thể xóa state local, không phải rollback dữ liệu server. Cookie/session có vòng đời riêng; không đặt mật khẩu hoặc token dài hạn trong ví dụ storage chỉ để làm tiện.

Tự kiểm tra: tắt mạng trong lúc gửi form, kết quả trên màn hình phải ra sao? Có thể request đã tới server nhưng client chưa nhận response, nên “thử lại” không tự bảo đảm không tạo trùng. Nguồn: [MDN curriculum](https://developer.mozilla.org/en-US/curriculum/), [Fetch](https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API/Using_Fetch).
<!-- beginner-expansion-1.1 -->

## Từ cấu trúc tới hành vi theo từng lớp

Trước tiên form cần label/input/button đúng. Sau đó CSS quyết định bố cục, JS xử lý submit và state, request lấy data. Nếu bấm Enter làm reload, kiểm event submit/preventDefault; nếu request404, kiểm URL/server; nếu data đúng nhưng UI cũ, kiểm render/state. Không thêm framework để che một lỗi DOM chưa hiểu.

Bốn trạng thái UI gồm loading, data, empty, error. Empty là đọc thành công không có row, khác không đọc được. Hiển thị input bằng textContent để giữ nó là text. Browser chạy JS, không chạy kiểu TypeScript hay code Java server.

[Walkthrough S08](../walkthroughs/S08.md) có đủ HTML/CSS/JS/fixture, static server, các output và cách thử offline/404/keyboard.
