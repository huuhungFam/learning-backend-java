import { describe, expect, it } from "vitest";
import { toMoney } from "./format";

describe("toMoney", () => {
  it("dùng 0 khi Backend chưa trả giá trị", () => {
    expect(toMoney(undefined)).toContain("0");
  });

  it("giữ phần giá trị của số tiền", () => {
    const result = toMoney(1200);
    expect(result).toContain("1.200");
  });
});
