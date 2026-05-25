# Phân tích: Vì sao Parameterized Logging tối ưu hơn dùng dấu +

## 1. Dùng dấu + luôn tạo chuỗi trước khi ghi log

Ví dụ:

- Java sẽ thực hiện nối chuỗi ngay lập tức bằng StringBuilder.
- Việc nối chuỗi vẫn xảy ra dù level log hiện tại có được bật hay không.
- Điều này làm tốn CPU và bộ nhớ không cần thiết.

---

## 2. Parameterized {} chỉ format khi cần thiết

Ví dụ:

- SLF4J sẽ kiểm tra log level trước.
- Nếu INFO bị tắt thì hệ thống sẽ không format chuỗi.
- Giúp giảm việc tạo object và tiết kiệm tài nguyên hệ thống.

---

## 3. Code ngắn gọn và dễ bảo trì hơn

- Không cần nối chuỗi dài bằng dấu +.
- Dễ đọc và chuyên nghiệp hơn.
- Giảm lỗi khi copy-paste log giữa nhiều class.

---

# Kết luận

- Dấu `+` → luôn tạo chuỗi, gây lãng phí tài nguyên.
- Parameterized `{}` → chỉ xử lý khi cần ghi log thật sự.
- Đây là chuẩn logging tối ưu trong Spring Boot và SLF4J.