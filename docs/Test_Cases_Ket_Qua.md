# Kịch Bản Kiểm Thử & Kết Quả QA (Test Cases) – Nhóm 5

**Người phụ trách:** Nguyễn Minh Đức (`TH06556`) – Scrum Master / Tester / Developer  
**Môi trường kiểm thử:** Windows 11 · IntelliJ IDEA · JDK 26 · Spring Boot 3.3.5 · Microsoft SQL Server (cổng `1433`, DB `shoe_store_db`) · Chrome

---

## 1. Bảng Danh sách Test Cases Chi Tiết

| Mã TC | Nhóm chức năng | Kịch bản kiểm thử | Dữ liệu đầu vào | Kết quả mong đợi | Trạng thái |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **TC-01** | Xác thực (Auth) | Đăng nhập hợp lệ với tài khoản ADMIN | `admin` / `123456` | Chuyển tới `/dashboard`, hiện badge `ADMIN` và đủ nút Thêm/Sửa/Xóa | ✅ PASS |
| **TC-02** | Xác thực (Auth) | Đăng nhập sai mật khẩu | `admin` / `000000` | Giữ tại `/login?error=true`, hiển thị thông báo sai tài khoản/mật khẩu | ✅ PASS |
| **TC-03** | Phân quyền | STAFF truy cập URL quản trị của ADMIN | Login `staff` → truy cập `/products/new` | Hệ thống chặn quyền và chuyển về trang `403 - Không có quyền truy cập` | ✅ PASS |
| **TC-04** | Bảo mật | Đăng ký nhân viên mới & kiểm tra mã hóa BCrypt | `/register` tạo tài khoản `staff02` | Tài khoản được gán `ROLE_STAFF`, cột `password` trong SQL Server bắt đầu bằng `$2a$10$` | ✅ PASS |
| **TC-05** | CRUD Hãng/DM | Thêm, Sửa và chặn Xóa mềm Hãng đang có sản phẩm | Xóa mềm hãng `Nike` đang có giày | Báo lỗi nghiệp vụ không cho xóa khi còn sản phẩm liên kết | ✅ PASS |
| **TC-06** | CRUD Sản phẩm | Thêm sản phẩm mới + biến thể khởi tạo | SKU `NK-TEST-01`, Size `41`, Đen, tồn `10`, giá `2.500.000` | Lưu thành công vào `products` & `product_variants`, đồng bộ `min_price = 2500000` | ✅ PASS |
| **TC-07** | Validate | Thêm sản phẩm trùng mã SKU đang hoạt động | SKU `NK-AF1-001` | Từ chối lưu và hiển thị lỗi "Mã SKU đã tồn tại" | ✅ PASS |
| **TC-08** | Xóa mềm | Xóa mềm sản phẩm và kiểm tra dữ liệu DB | Xóa sản phẩm test `NK-TEST-01` | Ẩn khỏi `/products`, trong SQL Server `is_deleted = 1` (vẫn giữ lịch sử) | ✅ PASS |
| **TC-09** | Lọc nâng cao | Lọc đa điều kiện bằng `ProductSpecification` | Hãng `Nike` + Size `40` + Màu `Trắng` + Giá `2tr–3tr` | Trả đúng sản phẩm thỏa đồng thời mọi điều kiện, không bị nhân bản dòng | ✅ PASS |
| **TC-10** | Phân trang & API | Sắp xếp `Pageable` & test JSON API | Sắp xếp `Giá tăng dần`, `GET /api/products` | Thứ tự tăng dần chính xác, giữ nguyên bộ lọc khi sang trang sau, API trả JSON hợp lệ | ✅ PASS |
| **TC-11** | Đơn hàng & Kho | Tạo đơn hợp lệ và kiểm tra trừ tồn kho | Mua 2 đôi `NK-AF1-40-WHT` (tồn 25) | Tạo đơn `PENDING`, tổng `5.300.000 đ`, tồn kho trong DB giảm còn `23` | ✅ PASS |
| **TC-12** | Đơn hàng & Kho | Đặt vượt số lượng tồn kho hiện có | Đặt 999 đôi cho biến thể còn 10 đôi | Báo lỗi nghiệp vụ thiếu tồn kho và rollback toàn bộ transaction | ✅ PASS |
| **TC-13** | Đơn hàng & Kho | Hủy đơn hàng và kiểm tra hoàn tồn kho | Đổi trạng thái đơn ở TC-11 sang `CANCELLED` | Trạng thái chuyển `Đã hủy`, tồn kho tự động cộng trả lại về `25` | ✅ PASS |
| **TC-14** | Đăng xuất | Đăng xuất và thử quay lại `/dashboard` | Bấm nút `Đăng xuất` → mở `/dashboard` | Hủy session, tự động điều hướng về `/login` | ✅ PASS |

---

## 2. Các vấn đề môi trường đã phát hiện & xử lý trong quá trình kiểm thử
1. **Chuyển đổi CSDL sang SQL Server cổng `1433`:** Chuyển từ `mysql-connector-j` sang `mssql-jdbc`, chuẩn hóa script `shoe_store_sqlserver.sql` với kiểu `NVARCHAR` hỗ trợ đầy đủ tiếng Việt.
2. **Tương thích Lombok trên JDK 26:** Nâng cấp `lombok.version` lên `1.18.48` ở cả dependency và `maven-compiler-plugin` → khắc phục dứt điểm lỗi `TypeTag :: UNKNOWN`, ứng dụng build & khởi động thành công 100%.
