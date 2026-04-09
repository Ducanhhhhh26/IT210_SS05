# Bản báo cáo phân tích thiết kế luồng Data Flow chỉnh sửa món ăn (Bài 3)

## 1. Mô tả luồng dữ liệu (Data Flow)
- **Bước 1 (View A -> Controller):** Tại View A (`dish-list.html`), người dùng nhấn nút "Chỉnh sửa" ứng với một món ăn. Một GET request được gửi đến server với chứa ID của món ăn truyền thông qua đường dẫn động (Path Variable), ví dụ: `/bai2/edit/10`.
- **Bước 2 (Controller -> Service):** Controller map với URL `/bai2/edit/{id}` tiếp nhận requst và bóc tách lấy `id`. Sau đó Controller gọi Service (`DishService.getDishById(id)`) để lấy đối tượng món ăn tương ứng.
- **Bước 3 (Service -> Controller):** Service tìm kiếm trong danh sách dữ liệu thực đơn. Nếu tìm thấy, đối tượng `Dish` được trả về Controller. Nếu không tìm thấy, trả về `null`.
- **Bước 4 (Controller xử lý và đẩy sang View):**
  - **Trường hợp hợp lệ (Tìm thấy món ăn):** Controller gán đối tượng `Dish` vào mô hình dữ liệu (`Model`) với tên biến là `dish`, điều hướng trả về giao diện `bai3/edit-dish`.
  - **Trường hợp không hợp lệ (Không tìm thấy):** Controller bắt lỗi ID không tồn tại và gán một biến FlashAttribute thông báo `"Không tìm thấy món ăn yêu cầu!"`. Sau đó, redirect người dùng quay trở lại trang danh sách `/bai2/dishes`.
- **Bước 5 (View B):** Tại View B (`edit-dish.html`), sử dụng thuộc tính `th:object="${dish}"` để nhận đối tượng từ Controller. Các thuộc tính bên trong form sử dụng `th:field="*{name}"`, `*{price}`,... để tự động điền sẵn các giá trị (binding) cũ của đối tượng vào các thẻ `<input>`.

## 2. Các biểu thức Thymeleaf sử dụng
- **`th:href="@{|/bai2/edit/${dish.id}|}"`**: Tạo đường dẫn động (cộng chuỗi/Literal substitution) đến trang chỉnh sửa.  
- **`th:object="${dish}"`**: Gán đối tượng trong biến `dish` thành model attribute cho đối tượng `<form>`.  
- **`th:field="*{tên_thuộc_tính}"`**: Liên kết (binding) 2 chiều (hiển thị + update) giữa thẻ input của HTML vào các trường thuộc tính của object ở biến `th:object`.
- **`th:text="${error}"`**: Hiển thị thông báo khi có lỗi. (Có thể hiển thị dựa thêm vào `th:if="${error != null}"`).
