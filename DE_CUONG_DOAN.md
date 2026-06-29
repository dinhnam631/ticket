# ĐỀ CƯƠNG ĐỒ ÁN TỐT NGHIỆP

## 1. Tên đề tài

- **Tiếng Việt:** Phát triển hệ thống quản lý bán vé sự kiện và xác thực vé bằng QR Code với giao diện Vue.js
- **Tiếng Anh:** Development of Event Ticket Management and QR Code Validation System with Vue.js Frontend

---

## 2. Lý do chọn đề tài

- Quản lý vé sự kiện hiện nay vẫn còn nhiều bất cập: mua vé thủ công, dễ xảy ra gian lận, khó kiểm soát tại cổng so với giải pháp số hóa.
- Một hệ thống tích hợp backend và frontend giúp:
  - Người tổ chức quản lý sự kiện, loại vé, doanh thu.
  - Khách hàng dễ dàng xem sự kiện và mua vé trực tuyến.
  - Nhân viên kiểm soát vé bằng quét QR nhanh và chính xác.
  - Admin quản lý hệ thống, người dùng và duyệt sự kiện.
- Dù hiện đã có nhiều trang web bán vé, nhưng đề tài này vẫn có ý nghĩa vì:
  - Em phát triển một giải pháp toàn diện từ đầu, không chỉ sử dụng nền tảng sẵn có.
  - Em tự thiết kế kiến trúc backend Spring Boot + PostgreSQL, bảo mật JWT/OAuth2, và frontend Vue.js.
  - Em tập trung vào nghiệp vụ thực tế: tạo sự kiện, quản lý ticket type, mua vé, xác thực vé bằng QR và quản lý hệ thống.
- Do đó, đề tài phù hợp đồ án tốt nghiệp vì vừa giải quyết bài toán thực tế, vừa giúp em chứng minh năng lực phát triển hệ thống phần mềm hoàn chỉnh.

---

## 3. Mục tiêu của đề tài

- **Mục tiêu chính:** Xây dựng hệ thống quản lý bán vé sự kiện có backend API với Java Spring Boot, cơ sở dữ liệu PostgreSQL, bảo mật JWT/OAuth2 cho phân quyền, tích hợp QR Code cho vé và frontend Vue.js phục vụ người dùng.
- **Kết quả mong đợi:** API backend đầy đủ cho các nghiệp vụ tạo/sửa/xóa sự kiện, quản lý loại vé, mua vé, xem sự kiện công khai, xác thực vé bằng QR Code và quản lý tài khoản; frontend Vue.js hỗ trợ trang hiển thị sự kiện công khai, trang quản trị tổ chức, trang mua vé, trang quản lý admin, trang kiểm tra vé cho nhân viên và trang cá nhân khách hàng.

---

## 4. Phạm vi nghiên cứu

- **Giới hạn kỹ thuật, công nghệ:**
  - Backend: Java Spring Boot, Spring Data JPA, Spring Security OAuth2 Resource Server
  - Database: PostgreSQL
  - QR Code: thư viện ZXing
  - Frontend: Vue.js, Vue Router, Axios
  - Chạy thử nghiệm cục bộ, có thể cấu hình bằng Docker Compose

- **Giới hạn đối tượng, dữ liệu:**
  - Đối tượng chính: admin quản lý hệ thống; organizer tạo và quản lý event, ticket type; khách hàng xem event, mua vé, quản lý vé; staff xác thực vé.
  - Dữ liệu nghiên cứu: User, Event, TicketType, Ticket, TicketValidation, QrCode, Complaint.
  - Không bao gồm: ứng dụng mobile native, cổng thanh toán gateway thực sự, hệ thống marketing/email/SMS phức tạp.

- **Phần nằm ngoại vi:**
  - Frontend chỉ xây dựng giao diện web, không xây dựng mobile app.
  - Thanh toán chỉ mô phỏng nghiệp vụ mua vé, không tích hợp gateway thực sự.
  - Hệ thống phân tán, microservices và triển khai production không nằm trong phạm vi.

---

## 5. Nội dung nghiên cứu

### 5.1 Phân tích và thiết kế

1. Nghiên cứu thực trạng quản lý vé sự kiện và các giải pháp hiện tại.
2. Phân tích nghiệp vụ hệ thống:
   - **Admin:** quản lý người dùng, duyệt sự kiện, xem thống kê doanh thu.
   - **Organizer:** tạo, sửa, xóa sự kiện, quản lý loại vé, báo cáo doanh thu.
   - **Khách hàng:** tìm kiếm, xem sự kiện, mua vé, quản lý vé cá nhân.
   - **Staff:** check-in/check-out qua QR code, xem lịch sử quét vé.
3. Thiết kế mô hình dữ liệu: User, Event, TicketType, Ticket, TicketValidation, QrCode, Complaint.
4. Thiết kế kiến trúc REST API backend.
5. Thiết kế kiến trúc frontend Vue.js và luồng tương tác.

### 5.2 Xây dựng Backend

1. Triển khai cơ sở dữ liệu:
   - Entity JPA, repository, migration DDL.
   - Kết nối PostgreSQL, cấu hình Hibernate.
2. API event: tạo, sửa, xóa, liệt kê, tìm kiếm sự kiện.
3. API ticket type: tạo, sửa, xóa loại vé, liệt kê theo event.
4. API mua vé: kiểm tra số lượng, tạo vé mới, cập nhật trạng thái.
5. API xác thực vé: check-in qua QR code, check-out, lịch sử quét vé.
6. API quản lý người dùng: đăng ký, đăng nhập, cấp quyền.
7. API admin: duyệt sự kiện, khóa/mở tài khoản, thống kê doanh thu.
8. Bảo mật JWT/OAuth2, phân quyền theo role ADMIN/ORGANIZER/STAFF/CUSTOMER.
9. Xử lý ngoại lệ, validation dữ liệu.

### 5.3 Xây dựng Frontend

1. **Trang công khai:** danh sách sự kiện, tìm kiếm, chi tiết sự kiện.
2. **Trang khách hàng:**
   - Đăng ký, đăng nhập, quên mật khẩu.
   - Mua vé, xem QR code vé, quản lý vé đã mua.
   - Xem thông tin cá nhân, lịch sử mua vé.
3. **Trang organizer:**
   - Dashboard quản lý event, tạo/sửa/xóa event.
   - Quản lý loại vé (vé thường, VIP, Early Bird).
   - Báo cáo doanh thu, thống kê vé bán, vé còn lại, tỷ lệ lấp đầy.
4. **Trang admin:**
   - Quản lý tài khoản người dùng (khóa, mở, phân quyền).
   - Duyệt sự kiện, từ chối với lý do.
   - Thống kê doanh thu toàn hệ thống, số lượng vé bán, event theo tháng/quý/năm.
   - Quản lý khiếu nại: tiếp nhận, xử lý yêu cầu hoàn vé.
5. **Trang staff:**
   - Check-in qua quét QR code.
   - Check-out ghi nhận thời gian rời sự kiện.
   - Xem lịch sử quét vé, kiểm tra vé hợp lệ, vé đã sử dụng, vé bị hủy.

### 5.4 Chức năng QR Code

1. Tạo mã QR cho mỗi vé bán.
2. Mã hóa QR chứa thông tin vé (ID vé, thông tin event).
3. Phát hiện gian lận: quét nhiều lần, vé bị hủy, vé đã sử dụng, QR không hợp lệ.
4. Token QR hết hạn sau khi check-in.
5. Lưu trữ thông tin QR trong database.

### 5.5 Kiểm thử

1. Unit test cho service backend.
2. Kiểm thử tích hợp API.
3. Kiểm thử chức năng frontend.
4. Kiểm thử bảo mật.

### 5.6 Tài liệu

1. Hướng dẫn cài đặt backend, frontend.
2. Tài liệu API (Swagger/OpenAPI).
3. Báo cáo đồ án, hướng dẫn sử dụng hệ thống.

---

## 7. Kỹ thuật và công nghệ

| Thành phần       | Công nghệ                                    |
| ---------------- | -------------------------------------------- |
| Backend          | Java Spring Boot 3.x                         |
| Framework        | Spring Data JPA, Spring Security, Spring Web |
| Database         | PostgreSQL 14+                               |
| ORM              | Hibernate                                    |
| Bảo mật          | OAuth2 Resource Server, JWT                  |
| QR Code          | ZXing                                        |
| Frontend         | Vue.js 3.x                                   |
| Routing          | Vue Router                                   |
| HTTP Client      | Axios                                        |
| Build Tool       | Maven (Backend), Vite (Frontend)             |
| Containerization | Docker Compose                               |
| Testing          | JUnit, Mockito (Backend)                     |

---

## 8. Kế hoạch thực hiện

| Tuần | Thời gian   | Nội dung công việc                                                      |
| ---- | ----------- | ----------------------------------------------------------------------- |
| 1    | 19/4 – 25/4 | Tìm hiểu nghiệp vụ, khảo sát dự án, xác định yêu cầu backend + frontend |
| 2    | 26/4 – 2/5  | Phân tích bài toán, thiết kế sơ đồ ER, mockup giao diện, xác định API   |
| 3    | 3/5 – 9/5   | Thiết kế mô hình dữ liệu, entity JPA, repository, cấu hình PostgreSQL   |
| 4    | 10/5 – 16/5 | Xây dựng API event, user authentication, giao diện danh sách sự kiện    |
| 5    | 17/5 – 23/5 | Xây dựng API ticket type, mua vé, giao diện mua vé và hiển thị QR       |
| 6    | 24/5 – 30/5 | Triển khai QR code generation, xác thực vé, giao diện check-in staff    |
| 7    | 31/5 – 6/6  | Xây dựng quản lý admin (duyệt event, khóa tài khoản, thống kê)          |
| 8    | 7/6 – 13/6  | Hoàn thiện bảo mật, dashboard organizer, báo cáo doanh thu              |
| 9    | 14/6 – 20/6 | Kiểm thử, sửa lỗi, hoàn thiện chức năng, tối ưu frontend                |
| 10   | 21/6 – 7/8  | Viết báo cáo, tài liệu, hướng dẫn cài đặt, chuẩn bị demo và bảo vệ      |

---

## 9. Kết quả mong đợi

- Hệ thống backend API hoàn chỉnh cho tất cả chức năng.
- Hệ thống frontend web hoàn chỉnh với giao diện thân thiện.
- Cơ sở dữ liệu PostgreSQL lưu trữ dữ liệu.
- Tích hợp QR code cho vé, phát hiện gian lận.
- Bảo mật JWT/OAuth2 với phân quyền rõ ràng.
- Báo cáo đồ án, tài liệu kỹ thuật, hướng dẫn sử dụng.
- Demo chức năng hoàn toàn.

---

## 10. Đóng góp của đề tài

- Cung cấp mô hình quản lý vé sự kiện hiện đại cho tổ chức sự kiện nhỏ và vừa.
- Minh họa cách kết hợp backend, frontend, database và bảo mật trong một ứng dụng thực tế.
- Giúp sinh viên nắm vững kiến thức phát triển hệ thống web full-stack.
- Có thể mở rộng, tùy biến cho các nhu cầu thực tế khác nhau.
