# TypeScript: làm hợp đồng dữ liệu rõ hơn

<a id="types"></a>
## Kiểu giúp phát hiện lỗi trước khi chạy

TypeScript kiểm tra code rồi tạo JavaScript. Browser cuối cùng chạy JavaScript; kiểu không tồn tại như một lớp xác thực tự động của JSON nhận từ mạng. Viết `payload as ReadingItem` chỉ khẳng định với compiler, không kiểm payload có đủ field lúc chạy. Chưa cần biết API Angular để hiểu điều này.

```typescript
type ReadingState = 'OPEN' | 'DONE';
interface ReadingItem {
  id: number;
  title: string;
  state: ReadingState;
}
function label(item: ReadingItem): string {
  return `${item.id}: ${item.title}`;
}
```

Compiler phát hiện truyền thiếu title hoặc sai tên trạng thái trong code được kiểm. Dữ liệu bên ngoài vẫn cần được kiểm ở ranh giới phù hợp. Đừng dùng `as ReadingItem` chỉ để tắt thông báo mà chưa biết dữ liệu thật.

<a id="narrowing"></a>
## Union, null và narrowing

Một kết quả tìm có thể là `ReadingItem | undefined`. Trước khi dùng item.title, kiểm item có tồn tại. Compiler theo nhánh điều kiện để thu hẹp kiểu, gọi là narrowing. Dấu `!` sau biến là lời khẳng định của người viết, không thêm kiểm tra runtime.

```typescript
function titleOrFallback(item: ReadingItem | undefined): string {
  if (item === undefined) return 'Not found';
  return item.title;
}
```

strict null giúp thấy đường thiếu dữ liệu sớm. Khi UI chưa tải xong, hãy mô hình hóa state thay vì tạo object giả có id=0 và coi như đã có dữ liệu.

<a id="generics"></a>
## Generic giữ thông tin kiểu

`Page<T>` có items là T[] và metadata page/size. Nó cho phép dùng cùng cấu trúc trang với nhiều kiểu row mà không biến mọi thứ thành any. Generic không tự ép JSON thỏa schema.

`unknown` buộc kiểm trước khi dùng; `any` bỏ nhiều kiểm tra. Khi nhận dữ liệu không chắc chắn, unknown thường diễn tả sự thật tốt hơn. Interface/type dùng theo mục tiêu diễn tả; không cần tranh luận cú pháp trước khi có hợp đồng dữ liệu rõ.

<a id="modules"></a>
## Module, npm và lockfile

Module chia code qua import/export. npm quản lý package; `package.json` khai báo yêu cầu, lockfile ghi cây phiên bản được giải quyết. `npm ci` dùng lockfile để cài tái lập, còn `npm install` có thể cập nhật việc giải quyết dependency theo khai báo.

Không xóa lockfile như bước đầu chữa mọi lỗi. Kiểm Node/TypeScript/Angular có tương thích không, thư mục hiện tại có đúng project không và lỗi xảy ra ở bước compile hay chạy. TypeScript mới nhất không nhất thiết phù hợp Angular đang học.

Tự kiểm tra: vì sao một object JSON thiếu title vẫn có thể lọt vào ứng dụng dù biến được khai báo ReadingItem? Nguồn: [TypeScript Handbook](https://www.typescriptlang.org/docs/handbook/intro.html), [Angular compatibility](https://angular.dev/reference/versions).
<!-- beginner-expansion-1.1 -->

## Đọc Page<T> như một cái hộp có nhãn

Page<Color> là trang có items Color[]; Page<Account> vẫn cùng metadata nhưng items Account[]. Generic giữ kiểu row để compiler không cho đọc displayName trên Color. Nó không tự chuyển JSON thành dữ liệu đúng hay kiểm mọi field runtime. Union T/undefined giúp biểu diễn “không tìm thấy” thay object giả id0.

Ở giai đoạn TS thuần, chưa cần hiểu HttpClient trong câu lưu ý đầu chương; đó là ví dụ ứng dụng sau. Bắt đầu bằng object literal/hàm và compiler strict. Xem output JavaScript để thấy type được xóa, import/export vẫn cần module runtime đúng.

[Walkthrough S09](../walkthroughs/S09.md) có Page<T> đầy đủ, hai file, module NodeNext, câu lệnh compile/run và lỗi missing field có thể tự quan sát.
