# Nhóm 5 - Hệ thống Quản lý Cửa hàng Bán Giày (ShoeStore Management)

Dự án xây dựng phần mềm **Quản lý cửa hàng bán giày** áp dụng quy trình **Agile Scrum** kết hợp **Spring Boot 3 + Spring Data JPA + Spring Security + Microsoft SQL Server + Thymeleaf & Bootstrap 5**.

## 1. Thành viên Nhóm 5 (Scrum Team)

| STT | Họ và Tên | Mã SV | Vai trò | Nhiệm vụ trọng tâm |
| :---: | :--- | :---: | :--- | :--- |
| 1 | **Vũ Công Tùng** | PH63936 | Product Owner / Developer | Chốt mục tiêu, Product Backlog, kiến trúc Java/SQL & nghiệm thu |
| 2 | **Nguyễn Minh Đức** | - | Scrum Master / QA | Điều phối Sprint, họp Scrum, kiểm thử chức năng & tích hợp |
| 3 | **Võ Văn Nam** | - | Designer / BA (UI/UX) | Phân tích nghiệp vụ (BA), thiết kế giao diện tiếng Việt & UX |

## 2. Công nghệ sử dụng (Tech Stack)

- **Backend:** Java 17+, Spring Boot 3.3.5, Spring Data JPA (Hibernate 6), Spring Security 6 (BCrypt), Bean Validation, Lombok
- **Database:** Microsoft SQL Server (cổng `1433`, driver `mssql-jdbc`)
- **Frontend:** Thymeleaf + Thymeleaf Spring Security 6 Extras + Bootstrap 5.3 + Bootstrap Icons
- **Build tool:** Apache Maven

## 3. Tính năng chính

- **Thiết kế 8 bảng chuẩn hóa + xóa mềm (`is_deleted`):** `roles`, `users`, `user_roles`, `brands`, `categories`, `products`, `product_variants`, `orders`, `order_details`.
- **Phân quyền & Bảo mật (`Spring Security + BCrypt`):**
  - Đăng nhập (`/login`), Đăng ký tài khoản nhân viên (`/register`), Đăng xuất (`/logout`), trang từ chối quyền `403`.
  - **ADMIN:** Toàn quyền Thêm / Sửa / Xóa mềm Sản phẩm, Biến thể, Hãng giày, Danh mục, Đơn hàng.
  - **STAFF:** Xem & lọc sản phẩm, xem hãng/danh mục, tạo đơn hàng và cập nhật trạng thái đơn.
- **Full CRUD & Quản lý biến thể:** Quản lý đầy đủ Size, Màu sắc, Tồn kho, Giá bán theo từng biến thể sản phẩm.
- **Tìm kiếm & Lọc nâng cao (`JPA Specification`):** Tìm theo tên / mã SKU; lọc đa điều kiện theo Hãng, Danh mục, Khoảng giá (min–max), Size, Màu sắc.
- **Phân trang & Sắp xếp (`Pageable`):** Sắp xếp theo mới nhất, giá tăng dần, giá giảm dần, tên A → Z.
- **Quản lý Đơn hàng & Tồn kho tự động:** Tự động kiểm tra và trừ tồn kho khi tạo đơn, tự động hoàn kho khi hủy đơn (`@Transactional`).
- **REST API đọc nhanh:** `GET /api/products` và `GET /api/products/{id}` hỗ trợ kiểm thử với Postman.

## 4. Hướng dẫn cài đặt & chạy trên IntelliJ IDEA

1. **Tạo Database trên SQL Server (SSMS):**
   - Mở **SSMS** → bấm `Ctrl + O` chọn file `shoe_store_sqlserver.sql` → bấm **`F5` (Execute)**.
   - Database `shoe_store_db` cùng 9 bảng và dữ liệu mẫu (5 hãng, 4 danh mục, 8 mẫu giày, 23 biến thể, 2 đơn hàng, 2 tài khoản) sẽ được tạo tự động.
2. **Cấu hình kết nối:**
   - Mở `src/main/resources/application.properties` và cập nhật `username` / `password` của tài khoản SQL Server (`sa`) trên máy bạn:
     ```properties
     spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=shoe_store_db;encrypt=true;trustServerCertificate=true
     spring.datasource.username=sa
     spring.datasource.password=123456
     ```
3. **Chạy dự án trên IntelliJ IDEA:**
   - Mở file `pom.xml` dạng Maven Project → bấm **Reload All Maven Projects**.
   - Bật **Settings → Compiler → Annotation Processors → Enable annotation processing**.
   - Chạy class `com.shoestore.ShoeStoreApplication`.
4. **Truy cập ứng dụng:**
   - Mở trình duyệt vào **http://localhost:8080/login**

## 5. Tài khoản test có sẵn

| Vai trò | Username | Password |
| :--- | :--- | :--- |
| **ADMIN** | `admin` | `123456` |
| **STAFF** | `staff` | `123456` |
