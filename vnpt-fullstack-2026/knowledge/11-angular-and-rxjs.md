# Angular: chia màn hình và quản lý luồng dữ liệu

<a id="components"></a>
## Component là một phần giao diện có trách nhiệm

Component gồm lớp điều khiển, template và style. Standalone component khai báo các phần cần dùng qua imports khi cần, tránh phải bắt đầu với NgModule. Một component danh sách không nên chứa toàn bộ đăng nhập, truy vấn và mọi dialog của ứng dụng.

```typescript
import {Component, signal} from '@angular/core';
@Component({
  selector: 'app-counter',
  template: `<button (click)="increment()">{{ count() }}</button>`
})
export class Counter {
  readonly count = signal(0);
  increment() { this.count.update(n => n + 1); }
}
```

`count()` đọc signal; click gọi method để cập nhật nó. Template có giới hạn cú pháp khác file TypeScript, nên đặt phép xử lý trong method giúp dễ đọc và test. Xem snapshot đã build trong [verification](../_support/verification/README.md) để đối chiếu cấu trúc hoàn chỉnh.

Input đưa dữ liệu vào component con, output báo sự kiện ra ngoài. Lifecycle giúp biết khi nào dữ liệu/view sẵn sàng và khi nào cần dọn. Đừng dùng lifecycle để gọi API lặp vô hạn do mỗi lần render lại phát request.

<a id="services-routing"></a>
## Service, DI và router

Service chứa hành vi dùng chung hoặc truy cập API; DI cung cấp instance. State trong service được cung cấp toàn ứng dụng có thể sống lâu hơn một trang. Khi logout cần xóa state user/cache thuộc phiên trước, không chỉ chuyển route.

Router nối URL với view; lazy loading trì hoãn tải phần chưa dùng. Route guard giúp trải nghiệm điều hướng, không bảo vệ dữ liệu server trước request trực tiếp. Server phải áp cùng quy tắc quyền cho danh sách, chi tiết và thao tác.

<a id="forms"></a>
## Typed Reactive Forms

FormControl giữ giá trị/trạng thái của một trường; FormGroup gom nhóm. Validator mô tả ràng buộc như required/maxlength. Control có thể nullable tùy cấu hình; nonNullable giúp kiểu rõ khi field luôn là chuỗi.

```typescript
const title = new FormControl('', {
  nonNullable: true,
  validators: [Validators.required, Validators.maxLength(120)]
});
```

Đoạn này cần import `FormControl` và `Validators`, nằm trong project Angular đã thiết lập. Khi submit, hiển thị lỗi gắn với field, giữ dữ liệu người dùng đã nhập nếu server từ chối. Frontend trim/title validation phải khớp hợp đồng server; không chỉ disabled button rồi bỏ server validation.

<a id="observables"></a>
## Observable và luồng bất đồng bộ

Observable biểu diễn chuỗi thông báo theo thời gian. HTTP Observable thường phát kết quả rồi complete; nhiều nguồn khác có thể sống lâu. Subscribe tạo việc quan sát/thực thi tùy nguồn. Subscribe nhiều lần vào HTTP có thể tạo nhiều request, không mặc định cùng chia một response.

`map` chuyển giá trị; `debounceTime` đợi khoảng yên của input; `distinctUntilChanged` bỏ lần lặp liên tiếp; `switchMap` chuyển sang nguồn mới và bỏ subscription cũ. Hủy quan sát phía client không bảo đảm server đã hủy thao tác ghi, vì vậy không dùng switchMap như cơ chế chống tạo trùng khi submit nghiệp vụ.

Trước HTTP, có thể hiểu một pipeline nhỏ: `of(1, 2, 3).pipe(map(n => n * 2)).subscribe(value => console.log(value))` phát lần lượt 2, 4, 6 rồi complete; cần import of/map từ RxJS trong project đã có dependency. Mỗi lần phát đi qua map riêng, không phải toàn bộ array được nhân một lần. Đây là bước đệm trước luồng tìm kiếm từ sự kiện thực.

Ví dụ tìm kiếm: input → debounce → đổi query → switchMap GET → state dữ liệu/lỗi. Chọn vị trí catchError để một lần lỗi không làm luồng tìm kiếm chết vĩnh viễn. Những operator chưa dùng không cần học thuộc theo danh sách.

<a id="signals-http"></a>
## Signals, HTTP và interceptor

Signal phù hợp state đồng bộ của giao diện; computed mô tả dữ liệu suy ra. RxJS phù hợp luồng event/HTTP và phối hợp thời gian. Không cần viết cùng một state bằng cả signal, Subject và NgRx khi ứng dụng chưa có nhu cầu.

HttpClient làm request có kiểu; interceptor xử lý việc chung như mã tương quan hoặc header theo scope. Không gắn credential/token vào mọi URL kể cả dịch vụ ngoài. Với session, học proxy `/api` và CSRF theo [contract](../project/API_CONTRACT.md#auth), không chuyển sang JWT chỉ để né lỗi cookie.

<a id="ui-tests"></a>
## Material và kiểm thử giao diện

Material cung cấp component UI; bạn vẫn phải đặt label, cấu trúc thông báo và hành vi bàn phím hợp lý. SCSS hỗ trợ tổ chức style nhưng không thay hiểu cascade/layout.

TestBed tạo môi trường Angular để kiểm component/service. HttpTestingController giả lập request/response, nên có thể kiểm loading/error mà không mở server thật. Test đó không chứng minh CORS/cookie/proxy của browser thật; phần tích hợp/E2E có bằng chứng riêng.

Nguồn tra: [Angular guides](https://angular.dev/overview), [Reactive Forms](https://angular.dev/guide/forms/reactive-forms), [RxJS operators](https://rxjs.dev/guide/operators). Chọn bài trong catalog, không đọc toàn chương một buổi.
<!-- beginner-expansion-1.1 -->

## Ghép component vào ứng dụng trước khi mở rộng

Component có class, template và metadata. Viết file mới chưa làm nó xuất hiện: component cha phải import standalone child và đặt selector trong template. main.ts bootstrap root, router-outlet chọn view theo URL. Method xử lý click đổi signal; template đọc signal bằng lời gọi count().

Service root có lifetime dùng chung nên phù hợp hành vi/data chia sẻ, không mặc định giữ selection riêng của mọi trang. computed mô tả state suy ra từ một nguồn. HTTP Observable cần nhìn next/error/complete và ai quản subscription; không coi hai subscribe luôn chia cùng request.

[Walkthrough S09](../walkthroughs/S09.md) có tạo workspace/đặt file/chạy component; [S10](../walkthroughs/S10.md) có form, proxy, HTTP client, test và latest-query pipeline.
