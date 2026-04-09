# Báo cáo phân tích Input/Output Flow (Bài 2)

## 1. Định nghĩa cấu trúc đối tượng Dish
`Dish` object được định nghĩa tại package `com.example.ss05001.model.Dish` bao gồm các trường:
- `id` (int): Mã món ăn.
- `name` (String): Tên món ăn.
- `price` (double): Giá món ăn.
- `isAvailable` (boolean): Trạng thái món ăn (`true` = "Còn hàng", `false` = "Hết hàng").

## 2. Sơ đồ Luồng I/O từ Controller tới View

```text
 [Client Request] ---> HTTP GET /bai2/dishes
                             |
                      [DishController]
                             |
                             | 1. Gọi Service lấy List<Dish>
                             v
                       [DishService]
                             |
                             | 2. Trả về Danh sách List<Dish>
                             v
                      [DishController]
                             |
                             | 3. Model.addAttribute("dishes", List<Dish>)
                             | 4. return "bai2/dish-list"
                             v
                      [Thymeleaf ViewResolver]
                             |
                             | 5. Phân giải "bai2/dish-list.html"
                             v
              [dish-list.html (Thymeleaf Template)]
                             |
                             | 6. Đọc List<Dish> từ Model 
                             |   - Kiểm tra rỗng (Hiển thị thông báo nếu rỗng)
                             |   - th:each duyệt danh sách
                             |   - th:if / th:unless đánh giá isAvailable (định dạng màu đỏ nếu "Hết hàng")
                             v
                       [HTML Output] ---> Tới trình duyệt [Client]
```

## 3. Kiến trúc Source Code
- **Model:** `com.example.ss05001.model.Dish`
- **Controller:** `com.example.ss05001.controller.DishController`  
- **Service:** `com.example.ss05001.service.DishService` 
- **View:** `/WEB-INF/templates/bai2/dish-list.html`

Tất cả các thành phần đã được liên kết với nhau thông qua Spring MVC, và điều hướng URL chính bằng `/bai2/dishes`.
