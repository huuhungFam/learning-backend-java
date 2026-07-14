import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    proxy: {
      // Khi code frontend gọi "/api/v1/products", trình duyệt thật ra gửi request
      // tới Vite ở cổng 5173. Vite sẽ chuyển tiếp request đó sang Spring Boot
      // ở cổng 8080. Cách này giúp người mới học tránh bị kẹt bởi lỗi CORS quá sớm.
      "/api": {
        target: "http://localhost:8080",
        changeOrigin: true
      }
    }
  }
});
