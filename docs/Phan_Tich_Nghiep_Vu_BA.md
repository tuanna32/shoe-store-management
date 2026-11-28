# Tài Liệu Phân Tích Nghiệp Vụ (BA) & Thiết Kế UI/UX – Nhóm 5

**Người phụ trách:** Võ Văn Nam (`PH72639`) – Main Developer / Designer / BA  
**Dự án:** Hệ thống Quản lý Cửa hàng Bán Giày (Spring Boot 3 + SQL Server + Thymeleaf/Bootstrap 5)

---

## 1. Mục tiêu Sản phẩm (Product Goal)
Xây dựng hệ thống web quản lý cửa hàng bán giày cho phép quản trị viên và nhân viên quản lý tập trung danh mục hãng giày, loại giày, sản phẩm đa biến thể (Size, Màu sắc, Tồn kho, Giá bán), tìm kiếm lọc đa điều kiện nhanh chóng và xử lý đơn hàng đồng bộ tồn kho theo phân quyền rõ ràng.

---

## 2. Ma trận Phân quyền (ADMIN vs STAFF)

| Chức năng | ADMIN (`admin`) | STAFF (`staff`) | Quy tắc kiểm soát |
| :--- | :---: | :---: | :--- |
| Đăng nhập / Đăng xuất (`/login`, `/logout`) | ✅ | ✅ | BCryptPasswordEncoder + CSRF |
| Đăng ký tài khoản mới (`/register`) | ✅ | ✅ | Mặc định gán `ROLE_STAFF` |
| Xem Dashboard KPI (`/dashboard`) | ✅ | ✅ | Tổng SP, Tồn kho, Đơn hàng, Doanh thu |
| Xem, tìm kiếm, lọc sản phẩm (`/products`, `/api/products`) | ✅ | ✅ | JPA Specification + Pageable |
| Thêm / Sửa / Xóa mềm Hãng, Danh mục, Sản phẩm, Biến thể | ✅ | ❌ (`403`) | Chặn URL + `@PreAuthorize("hasRole('ADMIN')")` |
| Xem, tạo đơn hàng & cập nhật trạng thái đơn (`/orders`) | ✅ | ✅ | Kiểm tra & trừ tồn kho `@Transactional` |
| Xóa mềm đơn hàng (`/orders/{id}/delete`) | ✅ | ❌ (`403`) | Tự động hoàn tồn kho nếu đơn chưa hoàn thành/hủy |

---

## 3. Quy tắc Nghiệp vụ Cốt lõi (Business Rules)
1. **Xóa mềm (Soft Delete):** Tất cả bảng chính (`users`, `brands`, `categories`, `products`, `product_variants`, `orders`) sử dụng cột `is_deleted` để giữ toàn vẹn lịch sử hóa đơn.
2. **Ràng buộc dữ liệu:**
   - Mã SKU sản phẩm, tên Hãng, tên Danh mục không được trùng trong các bản ghi đang hoạt động.
   - Không cho xóa mềm Hãng hoặc Danh mục nếu vẫn còn sản phẩm đang bán thuộc Hãng/Danh mục đó.
   - Mỗi biến thể (`ProductVariant`) phân biệt theo cặp `(product_id, size, color)` đang hoạt động; tồn kho $\ge 0$, giá bán $> 0$.
3. **Đồng bộ giá hiển thị & lọc nâng cao:**
   - Trường `products.min_price` tự động đồng bộ qua `syncMinPrice()` mỗi khi biến thể thay đổi, giúp sắp xếp `Pageable` (Giá tăng dần / Giá giảm dần) chính xác trên SQL Server.
   - Bộ lọc đa điều kiện sử dụng `EXISTS` subquery trên `product_variants` để tránh nhân bản dòng khi phân trang.
4. **Quy tắc Đơn hàng & Tồn kho:**
   - Tự động gộp các dòng trùng biến thể khi tạo đơn; báo lỗi và rollback toàn bộ transaction nếu bất kỳ biến thể nào thiếu tồn kho.
   - Chuyển trạng thái đơn sang `CANCELLED` tự động hoàn trả lại số lượng tồn kho về `product_variants`.

---

## 4. Kiến trúc Màn hình UI/UX (Thymeleaf + Bootstrap 5)
- **Layout chung (`fragments/layout.html`):** Thanh điều hướng trên cùng (hiển thị username, badge vai trò `ADMIN`/`STAFF`, form Logout có CSRF) + Sidebar trái + Alert thông báo kết quả thao tác.
- **Nhóm màn hình đã triển khai:**
  1. Xác thực: `auth/login.html`, `auth/register.html`, `error/403.html`, `error/error.html`
  2. Tổng quan: `dashboard/index.html` (4 thẻ KPI + Đơn hàng mới + Sản phẩm mới)
  3. Kho giày: `products/list.html` (Bộ lọc 7 tiêu chí + Phân trang giữ bộ lọc), `products/form.html`, `products/detail.html`, `products/variant-form.html`
  4. Danh mục nền: `brands/*` (`list`, `form`, `detail`), `categories/*` (`list`, `form`, `detail`)
  5. Bán hàng: `orders/list.html`, `orders/form.html` (JS thêm/xóa dòng & tạm tính realtime), `orders/detail.html`, `orders/edit.html`
