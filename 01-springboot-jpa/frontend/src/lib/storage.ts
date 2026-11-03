const ACCESS_TOKEN_KEY = "mini-order.accessToken";
const REFRESH_TOKEN_KEY = "mini-order.refreshToken";

// localStorage là bộ nhớ nhỏ nằm trong trình duyệt.
// Ta lưu token ở đây để F5 trang không bị mất đăng nhập.
// Lưu ý khi đi làm: localStorage dễ dùng cho demo/học tập, nhưng dự án production
// cần cân nhắc thêm XSS, httpOnly cookie, thời hạn token và logout từ nhiều thiết bị.
export function saveTokens(accessToken: string, refreshToken: string) {
  localStorage.setItem(ACCESS_TOKEN_KEY, accessToken);
  localStorage.setItem(REFRESH_TOKEN_KEY, refreshToken);
}

export function getAccessToken() {
  return localStorage.getItem(ACCESS_TOKEN_KEY);
}

export function getRefreshToken() {
  return localStorage.getItem(REFRESH_TOKEN_KEY);
}

export function clearTokens() {
  localStorage.removeItem(ACCESS_TOKEN_KEY);
  localStorage.removeItem(REFRESH_TOKEN_KEY);
}
