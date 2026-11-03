import { ApiError } from "./api";
import { FieldErrors } from "./types";

// catch nhận unknown vì JavaScript cho phép throw bất kỳ giá trị nào.
// Ta phải thu hẹp kiểu trước khi đọc .message để TypeScript bảo vệ mình.
export function getErrorMessage(error: unknown) {
  if (error instanceof ApiError) {
    const firstFieldError = error.fieldErrors ? Object.values(error.fieldErrors)[0] : undefined;
    const details = firstFieldError ? `${error.message}: ${firstFieldError}` : error.message;
    return error.requestId ? `${details} (requestId: ${error.requestId})` : details;
  }

  if (error instanceof Error) {
    return error.message;
  }

  return "Có lỗi không xác định";
}

export function getFieldErrors(error: unknown): FieldErrors {
  return error instanceof ApiError ? (error.fieldErrors ?? {}) : {};
}
