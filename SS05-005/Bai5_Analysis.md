# Giải thích cơ chế bảo mật của ViewResolver

## 1. Vấn đề truy cập trực tiếp

Các file template (HTML, JSP,...) thường được đặt trong thư mục `/WEB-INF/`. Thư mục này được Java EE (Servlet Container như Tomcat, Jetty) quy định là **thư mục ẩn và được bảo vệ**. Nghĩa là người dùng từ trình duyệt không thể dùng URL như `http://domain/WEB-INF/templates/bai5/order-form.html` để truy cập trực tiếp để xem định dạng template này.

## 2. Spring MVC ViewResolver giải quyết bảo mật như thế nào?

Spring cấu hình `ViewResolver` (cụ thể là `ThymeleafViewResolver` kết hợp với `SpringResourceTemplateResolver`) với:
- **Prefix**: `/WEB-INF/templates/`
- **Suffix**: `.html`

Khi Controller trả về chuỗi `"bai5/order-form"`, `ViewResolver` sẽ tìm trong hệ thống file tại đường dẫn `/WEB-INF/templates/bai5/order-form.html`, xử lý template này (engine render) với các dữ liệu từ `Model`, sau đó xuất ra HTML thuần cho người dùng.

Bản thân Server (ngay từ cấp Java Web Container) có quyền truy cập vào nội bộ file bên trong `/WEB-INF/`, nhưng người dùng 외부 thì không. Do đó:

- **Ngăn chặn truy cập file HTML tĩnh**: Người dùng không thể copy giao diện HTML chưa render hay xem các giá trị `th:*` hoặc code bí mật nấp trong template.
- **Che giấu cấu trúc thư mục**: Ẩn giấu cách tổ chức thư mục mã nguồn.
- **Render được kiểm soát**: Đảm bảo tất cả View đều được Controller đi qua, từ đó các Filter (như kiểm tra Auth, log, ...) mới có tác dụng (Security Layer).

Như vậy, thông qua việc đặt file ở thư mục `/WEB-INF/` kết hợp cơ chế `Prefix/Suffix` của `ViewResolver`, Spring MVC vừa tái sử dụng lại được tên ngắn dễ hiểu trong Controller, lại mượn luôn sức cơ chế bảo mật gốc của chuẩn Servlet API (Java EE) để ngăn client thâm nhập hệ thống.
