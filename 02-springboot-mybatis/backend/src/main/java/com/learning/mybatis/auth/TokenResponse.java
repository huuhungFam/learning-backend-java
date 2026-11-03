// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;



/** Mapping được service gọi bằng constructor, không cần MapStruct. */
public class TokenResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final String accessToken; // JWT ngắn hạn để gọi API.
    private final String refreshToken; // Token dài hạn thô, chỉ trả về client một lần cho mỗi lần tạo.
    private final String tokenType; // Luôn là Bearer trong project.
    private final long expiresIn; // Số giây sống của access token.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public TokenResponse(String accessToken, String refreshToken, String tokenType, long expiresIn) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.accessToken = accessToken; // Chốt giá trị accessToken vào response.
        this.refreshToken = refreshToken; // Chốt giá trị refreshToken vào response.
        this.tokenType = tokenType; // Chốt giá trị tokenType vào response.
        this.expiresIn = expiresIn; // Chốt giá trị expiresIn vào response.
    } // Kết thúc constructor.
    public String getAccessToken() { return accessToken; } // JWT ngắn hạn để gọi API.
    public String getRefreshToken() { return refreshToken; } // Token dài hạn thô, chỉ trả về client một lần cho mỗi lần tạo.
    public String getTokenType() { return tokenType; } // Luôn là Bearer trong project.
    public long getExpiresIn() { return expiresIn; } // Số giây sống của access token.
} // Kết thúc TokenResponse.

