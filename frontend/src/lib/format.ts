// Hàm thuần: cùng một đầu vào luôn cho cùng một đầu ra, không gọi API và không sửa state.
// Đây là loại code dễ viết unit test nhất, nên được chọn làm bài test Frontend đầu tiên.
export function toMoney(value?: number) {
  return new Intl.NumberFormat("vi-VN", {
    style: "currency",
    currency: "USD"
  }).format(value ?? 0);
}
