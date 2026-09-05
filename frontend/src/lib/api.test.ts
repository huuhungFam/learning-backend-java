import { beforeEach, describe, expect, it, vi } from "vitest";

const storage = vi.hoisted(() => {
  const state = { accessToken: "expired-access", refreshToken: "refresh-old" as string | null };
  return {
    state,
    getAccessToken: vi.fn(() => state.accessToken),
    getRefreshToken: vi.fn(() => state.refreshToken),
    saveTokens: vi.fn((accessToken: string, refreshToken: string) => {
      state.accessToken = accessToken;
      state.refreshToken = refreshToken;
    }),
    clearTokens: vi.fn(() => {
      state.accessToken = "";
      state.refreshToken = null;
    })
  };
});

vi.mock("./storage", () => storage);

import { ApiError, categoryApi, productApi } from "./api";

function jsonResponse(body: unknown, status = 200, headers: Record<string, string> = {}) {
  return new Response(JSON.stringify(body), {
    status,
    headers: { "Content-Type": "application/json", ...headers }
  });
}

describe("API wrapper", () => {
  beforeEach(() => {
    storage.state.accessToken = "expired-access";
    storage.state.refreshToken = "refresh-old";
    vi.clearAllMocks();
    vi.unstubAllGlobals();
  });

  it("chỉ gửi một refresh request khi nhiều API cùng nhận 401", async () => {
    let categoryCalls = 0;
    let productCalls = 0;
    let releaseRefresh!: (response: Response) => void;
    const pendingRefresh = new Promise<Response>((resolve) => {
      releaseRefresh = resolve;
    });

    const fetchMock = vi.fn((input: string | URL | Request, _options?: RequestInit) => {
      const url = String(input);
      if (url.endsWith("/auth/refresh")) {
        return pendingRefresh;
      }
      if (url.includes("/categories")) {
        categoryCalls += 1;
        return Promise.resolve(
          categoryCalls === 1
            ? jsonResponse({ status: 401, message: "Token hết hạn" }, 401)
            : jsonResponse({ status: 200, message: "OK", data: [] })
        );
      }
      productCalls += 1;
      return Promise.resolve(
        productCalls === 1
          ? jsonResponse({ status: 401, message: "Token hết hạn" }, 401)
          : jsonResponse({
              status: 200,
              message: "OK",
              data: { content: [], page: 1, size: 10, totalElements: 0, totalPages: 0, last: true }
            })
      );
    });
    vi.stubGlobal("fetch", fetchMock);

    const requests = Promise.all([categoryApi.list(), productApi.list()]);
    await vi.waitFor(() => {
      expect(fetchMock.mock.calls.filter(([url]) => String(url).endsWith("/auth/refresh"))).toHaveLength(1);
    });

    releaseRefresh(
      jsonResponse({
        status: 200,
        message: "OK",
        data: { accessToken: "access-new", refreshToken: "refresh-new", tokenType: "Bearer" }
      })
    );

    await expect(requests).resolves.toBeDefined();
    expect(storage.saveTokens).toHaveBeenCalledOnce();
    expect(storage.clearTokens).not.toHaveBeenCalled();
    expect(categoryCalls).toBe(2);
    expect(productCalls).toBe(2);

    const retryHeaders = fetchMock.mock.calls
      .filter(([url]) => !String(url).endsWith("/auth/refresh"))
      .slice(-2)
      .map(([, options]) => (options?.headers as Record<string, string>).Authorization);
    expect(retryHeaders).toEqual(["Bearer access-new", "Bearer access-new"]);
  });

  it("giữ HTTP status và requestId khi upstream trả lỗi không phải JSON", async () => {
    const fetchMock = vi.fn((_input: string | URL | Request, _options?: RequestInit) =>
      Promise.resolve(
        new Response("Bad gateway", {
          status: 502,
          statusText: "Bad Gateway",
          headers: { "X-Request-Id": "gateway-502" }
        })
      )
    );
    vi.stubGlobal("fetch", fetchMock);

    const error = await productApi.list().catch((caught: unknown) => caught);

    expect(error).toBeInstanceOf(ApiError);
    expect(error).toMatchObject({ status: 502, requestId: "gateway-502", message: "Bad Gateway" });
    const requestOptions = fetchMock.mock.calls[0][1] as RequestInit;
    expect(requestOptions.body).toBeUndefined();
    expect(requestOptions.headers).toMatchObject({ Accept: "application/json" });
    expect(requestOptions.headers).not.toHaveProperty("Content-Type");
  });

  it("xóa phiên cục bộ khi API trả 401 nhưng không còn refresh token", async () => {
    storage.state.refreshToken = null;
    const fetchMock = vi.fn(() =>
      Promise.resolve(jsonResponse({ status: 401, code: "AUTH_1008", message: "Token không hợp lệ" }, 401))
    );
    vi.stubGlobal("fetch", fetchMock);

    await expect(categoryApi.list()).rejects.toMatchObject({ status: 401, code: "AUTH_1008" });

    expect(fetchMock).toHaveBeenCalledOnce();
    expect(storage.clearTokens).toHaveBeenCalledOnce();
  });
});
