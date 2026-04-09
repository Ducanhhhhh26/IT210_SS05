# Báo cáo sửa lỗi cấu hình Thymeleaf

Dựa trên yêu cầu và "hiện trường giả", đoạn cấu hình Thymeleaf mà lập trình viên cũ thêm vào mắc ít nhất 2 điểm sai cơ bản sau:

### 1. Cấu hình `prefix` trỏ không đúng thư mục
**Sai:** `resolver.setPrefix("/WEB-INF/views");`
**Đúng:** Phải cấu hình thành `resolver.setPrefix("/WEB-INF/templates/");` theo đúng yêu cầu là nhận diện các file trong thư mục `/WEB-INF/templates/`. Nếu thiếu dấu `/` ở cuối, đường dẫn khi ghép với tên view có thể bị sai.

### 2. Cấu hình `suffix` không đúng với định dạng HTML
**Sai:** `resolver.setSuffix(".jsp");`
**Đúng:** Trình xử lý của Thymeleaf được thiết kế mặc định để làm việc trên nền tảng hiển thị là `.html` thay vì `.jsp`. Phải đổi thành `resolver.setSuffix(".html");`.

---

**Giải pháp khắc phục:**
File `WebConfig.java` đã được viết lại để hỗ trợ Thymeleaf theo các chuẩn cấu hình mới nhất (kết hợp `SpringTemplateEngine` và `ThymeleafViewResolver`), giúp tích hợp vào Spring và render ra đúng các định dạng trang web. Cụ thể:
- Loại bỏ cấu hình `InternalResourceViewResolver` dành cho JSP cũ.
- Bổ sung `SpringResourceTemplateResolver`, thiết lập `prefix` là `/WEB-INF/templates/` và `suffix` là `.html`.
- Bổ sung `SpringTemplateEngine` và `ThymeleafViewResolver` kết hợp với encoding `UTF-8` để xử lý font chữ tiếng Việt tốt nhất nếu có.
