# Đánh giá sự đánh đổi giữa mã nguồn lặp lại và Thymeleaf Layout Dialect

## 1. Bảng so sánh phương pháp tiếp cận

| Tiêu chí | (A) Copy-paste Header/Footer (Mã lặp lại) | (B) Sử dụng Layout Dialect (`layout:decorate`) |
| :--- | :--- | :--- |
| **Bảo trì và Cập nhật** | Rất khó khăn. Bất kỳ thay đổi nào ở Header/Footer (ví dụ đổi logo, sđt) cũng yêu cầu sửa tất cả các file HTML. Dễ dẫn đến sai sót và bỏ sót. | Rất dễ dàng. Chỉ cần cập nhật ở file `main-layout.html` duy nhất, mọi trang khác sẽ tự động thay đổi theo. |
| **Tính tái sử dụng & DRY** | Kém (Vi phạm nguyên tắc DRY - Don't Repeat Yourself). | Tốt (Tuân thủ nguyên tắc DRY). Code được phân tách rõ ràng. |
| **Kích thước dự án (Số dòng code)** | Tăng lên nhanh chóng theo số lượng trang. Dung lượng file lớn hơn do phải chứa mã HTML trùng lặp. | Giảm thiểu đáng kể. Các view chi tiết chỉ chứa code đặc thù của riêng nó. |
| **Tốc độ phát triển ban đầu** | Nhanh đối với người mới bắt đầu (không cần phải cấu hình thêm thư viện hoặc file). | Cần một chút thời gian ban đầu để cài đặt dependency, thêm Bean `LayoutDialect` và định nghĩa cấu trúc layout. |
| **Hiệu suất (Performance)** | Không có độ trễ do template engine cấu trúc trực tiếp từ đầu đến cuối mà không phải giải quyết việc nối file. | Có overhead (độ trễ) rất nhỏ do engine phải đọc layout, đọc view, đánh giá các point `layout:fragment` và gộp lại trước khi xuất ra HTML cuối cùng. Tuy nhiên, mức độ này không đáng kể so với lợi thế bảo trì. |

---

## 2. Phân tích kỹ thuật: Tại sao phải đăng ký Bean LayoutDialect?

Khi sử dụng Layout Dialect (như `nz.net.ultraq.thymeleaf:thymeleaf-layout-dialect`), chúng ta bắt buộc phải đăng ký đối tượng `LayoutDialect` thành một Bean và thêm vào `SpringTemplateEngine` ở mã Java vì các lý do sau:

1. **Khả năng mở rộng của Thymeleaf:** Thymeleaf core (`SpringTemplateEngine`) mặc định chỉ hiểu và xử lý bộ từ khóa tiêu chuẩn (Standard Dialect) bắt đầu bằng tiền tố `th:` (như `th:text`, `th:each`).
2. **Không phải thành phần mặc định:** `layout:decorate` và `layout:fragment` là bộ tiền tố mở rộng của một thư viện bên thứ 3 (Thymeleaf Layout Dialect của Ultraq), không phải tính năng gốc có sẵn của Spring Boot + Thymeleaf.
3. **Quá trình Parsing (Phân tích cú pháp):** Khi engine đọc file giao diện, nếu không được cấu hình `LayoutDialect`, nó sẽ không biết cách xử lý các thẻ `layout:*` và bỏ qua chúng (hiểu nhầm đó là thuộc tính HTML tùy chỉnh thông thường). Giao diện sẽ mất hoàn toàn phần bố cục. Việc add/register thư viện này vào `SpringTemplateEngine` chính là cung cấp cho Engine tập quy tắc và logic để xử lý việc "trang trí layout" và tiêm các fragment. 
