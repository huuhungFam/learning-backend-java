import React from "react";
import ReactDOM from "react-dom/client";
import App from "./App";
import "./styles.css";

// ReactDOM.createRoot là điểm cắm ứng dụng React vào thẻ <div id="root">
// trong file index.html. Hãy hình dung index.html là căn phòng trống,
// còn App là toàn bộ nội thất được React dựng vào căn phòng đó.
ReactDOM.createRoot(document.getElementById("root")!).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
);
