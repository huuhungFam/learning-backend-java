import { describe, expect, it } from "vitest";
import { ApiError } from "./api";
import { getErrorMessage, getFieldErrors } from "./errors";

describe("error helpers", () => {
  it("lấy message và fieldErrors từ ApiError", () => {
    const error = new ApiError(
      {
        status: 400,
        message: "Dữ liệu không hợp lệ",
        fieldErrors: { name: "Tên không được để trống" }
      },
      "request-123"
    );

    expect(getErrorMessage(error)).toContain("Dữ liệu không hợp lệ");
    expect(getErrorMessage(error)).toContain("Tên không được để trống");
    expect(getErrorMessage(error)).toContain("request-123");
    expect(getFieldErrors(error)).toEqual({ name: "Tên không được để trống" });
  });

  it("không giả định unknown luôn có message", () => {
    expect(getErrorMessage("lỗi dạng chuỗi")).toBe("Có lỗi không xác định");
  });
});
