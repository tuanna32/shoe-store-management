# Bảng Phân Chia Công Việc & File Code – Nhóm 5

**Dự án:** Ứng dụng Quản lý Cửa hàng Bán Giày (ShoeStore Management)  
**Thời gian:** 02/11/2026 – 10/12/2026 (6 Tuần / 6 Sprint)  
**Nguyên tắc phân công:** Thực hành Agile Scrum theo hướng dẫn của Giảng viên — **cả 3 thành viên đều tham gia vai trò Developer và viết code đẩy lên Git**; thành viên giữ vai trò PO / SM (QA) có khối lượng code ít hơn thành viên làm Dev chính.

---

## 1. Tổng quan Vai trò & Tỷ lệ Khối lượng

| STT | Họ và Tên | MSSV | Vai trò Scrum | Tỷ lệ Code | Giờ Code | Giờ Scrum / BA / QA | Tổng giờ |
| :---: | :--- | :---: | :--- | :---: | :---: | :---: | :---: |
| 1 | **Vũ Công Tùng** | `PH63936` | Product Owner (PO) + Developer *(ít code hơn)* | **~28%** | 12h | 8h | **20h** (30%) |
| 2 | **Nguyễn Minh Đức** | `TH06556` | Scrum Master (SM) / QA + Developer *(ít code hơn)* | **~28%** | 12h | 10h | **22h** (33%) |
| 3 | **Võ Văn Nam** | `PH72639` | Main Developer + Designer / BA *(code nhiều nhất)* | **~44%** | 19h | 5h | **24h** (37%) |
| **TỔNG** | **3 thành viên** | — | **Developer: Vũ Công Tùng, Nguyễn Minh Đức, Võ Văn Nam** | **100%** | **43h** | **23h** | **66h** |

---

## 2. Phân chia File Code & Nhánh Git (Không trùng file, 0% conflict)

| Thành viên | Nhánh Git | Phạm vi Code phụ trách | Tài liệu đẩy lên Git |
| :--- | :--- | :--- | :--- |
| **Vũ Công Tùng** | `feature/auth-security` | `pom.xml`, `application.properties`, `ShoeStoreApplication.java`, `BaseEntity`, `Role`, `User`, `RoleName`, `RoleRepository`, `UserRepository`, `security/*`, `DataInitializer`, `exception/*`, `AuthService*`, `AuthController`, `DashboardService*`, `DashboardController` | `README.md`, `docs/Phan_Cong_Nhom_5.md`, review & merge nhánh `main` |
| **Nguyễn Minh Đức** | `feature/brand-category-qa` | `shoe_store_sqlserver.sql`, `Brand`, `Category`, `BrandRepository`, `CategoryRepository`, `BrandRequest`, `CategoryRequest`, `BrandService*`, `CategoryService*`, `BrandController`, `CategoryController`, `templates/brands/*`, `templates/categories/*` | `docs/Test_Cases_Ket_Qua.md` |
| **Võ Văn Nam** | `feature/product-order-ui` | `Product`, `ProductVariant`, `Order`, `OrderDetail`, `OrderStatus`, `ProductRepository`, `ProductVariantRepository`, `OrderRepository`, `OrderDetailRepository`, `specification/*`, DTO Product/Order, `ProductService*`, `OrderService*`, `ProductController`, `ProductApiController`, `OrderController`, `static/css/*`, `templates/fragments/*`, `templates/auth/*`, `templates/dashboard/*`, `templates/products/*`, `templates/orders/*`, `templates/error/*` | `docs/Phan_Tich_Nghiep_Vu_BA.md` |
