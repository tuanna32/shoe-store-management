# Nhóm 5 - Hệ thống Quản lý Cửa hàng Bán Giày (ShoeStore Management)

Dự án xây dựng phần mềm **Quản lý cửa hàng bán giày** áp dụng quy trình **Agile Scrum** kết hợp **Spring Boot 3 + Spring Data JPA + Spring Security + Microsoft SQL Server + Thymeleaf & Bootstrap 5**.

## 1. Thành viên Nhóm 5 & Phân công Công việc (Cả nhóm cùng viết code)

| STT | Họ và Tên | MSSV | Vai trò Scrum | Tỷ lệ Code | Nhiệm vụ chính | Nhánh Git |
| :---: | :--- | :---: | :--- | :---: | :--- | :--- |
| 1 | **Vũ Công Tùng** | `PH63936` | Product Owner (PO) + Developer *(ít code hơn)* | ~28% | Chốt Product Goal/Backlog, khởi tạo Spring Boot/Maven, Spring Security (BCrypt), Auth, Dashboard, quản lý Git `main` | `feature/auth-security` |
| 2 | **Nguyễn Minh Đức** | `TH06556` | Scrum Master (SM) / QA + Developer *(ít code hơn)* | ~28% | Điều phối Scrum, CSDL SQL Server (`shoe_store_sqlserver.sql`), CRUD Hãng & Danh mục, viết Test Cases & kiểm thử UAT | `feature/brand-category-qa` |
| 3 | **Võ Văn Nam** | `PH72639` | Main Developer + Designer / BA *(code nhiều nhất)* | ~44% | Phân tích nghiệp vụ (BA), code lõi Sản phẩm/Biến thể/Lọc Specification/Pageable/Đơn hàng & toàn bộ giao diện Thymeleaf/Bootstrap 5 | `feature/product-order-ui` |

### Tài liệu dự án trong Repository (`docs/`)
- Bảng phân chia công việc & file code chi tiết: [docs/Phan_Cong_Nhom_5.md](docs/Phan_Cong_Nhom_5.md)
- Tài liệu Phân tích nghiệp vụ (BA) & UI/UX: [docs/Phan_Tich_Nghiep_Vu_BA.md](docs/Phan_Tich_Nghiep_Vu_BA.md)
- Kịch bản & Kết quả Kiểm thử (QA): [docs/Test_Cases_Ket_Qua.md](docs/Test_Cases_Ket_Qua.md)

## 2. Công nghệ sử dụng (Tech Stack)

- **Backend:** Java 17+, Spring Boot 3.3.5, Spring Data JPA (Hibernate 6), Spring Security 6 (BCrypt), Bean Validation, Lombok `1.18.48`
- **Database:** Microsoft SQL Server (cổng `1433`, driver `mssql-jdbc`)
- **Frontend:** Thymeleaf + Thymeleaf Spring Security 6 Extras + Bootstrap 5.3 + Bootstrap Icons
- **Build tool:** Apache Maven

## 3. Tính năng chính

- **Thiết kế 9 bảng chuẩn hóa + xóa mềm (`is_deleted`):** `roles`, `users`, `user_roles`, `brands`, `categories`, `products`, `product_variants`, `orders`, `order_details`.
- **Phân quyền & Bảo mật (`Spring Security + BCrypt`):** Đăng nhập (`/login`), Đăng ký nhân viên (`/register`), Đăng xuất (`/logout`), trang từ chối quyền `403`; phân tách rõ **ADMIN** và **STAFF**.
- **Full CRUD & Biến thể:** Quản lý Hãng, Danh mục, Sản phẩm & Biến thể (Size, Màu sắc, Tồn kho, Giá bán).
- **Tìm kiếm & Lọc nâng cao (`JPA Specification`) + Phân trang (`Pageable`):** Tìm theo tên/SKU; lọc đa điều kiện theo Hãng, Danh mục, Khoảng giá min–max, Size, Màu sắc; sắp xếp mới nhất / giá tăng / giá giảm / tên A–Z.
- **Quản lý Đơn hàng & Tồn kho tự động:** Tự động kiểm tra & trừ tồn kho khi tạo đơn, tự động hoàn kho khi hủy đơn (`@Transactional`).
- **REST API đọc nhanh:** `GET /api/products` và `GET /api/products/{id}` hỗ trợ kiểm thử với Postman.

## 4. Hướng dẫn cài đặt & chạy trên IntelliJ IDEA

1. **Tạo Database trên SQL Server (SSMS):** Mở file `shoe_store_sqlserver.sql` → bấm **`F5` (Execute)**.
2. **Cấu hình kết nối:** Mở `src/main/resources/application.properties` và cập nhật `username` / `password` của SQL Server (`sa`) trên máy bạn.
3. **Chạy dự án trên IntelliJ IDEA:** Mở `pom.xml` dạng Maven Project → Reload Maven → bật Annotation Processing → Run `com.shoestore.ShoeStoreApplication`.
4. **Truy cập trình duyệt:** **http://localhost:8080/login** (`admin` / `123456` hoặc `staff` / `123456`).
