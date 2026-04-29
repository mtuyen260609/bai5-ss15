1. Thiết kế CSDL (ERD – mô tả)
Bảng voucher
id
code
discountType / value
quantity (số lượt còn lại)
status (ACTIVE / INACTIVE)
expiredAt
Bảng user
id
username
Bảng user_voucher (bảng lịch sử sử dụng)
id
user_id (FK)
voucher_id (FK)
used_at
Quan hệ:
user 1–n user_voucher
voucher 1–n user_voucher
2. Nguyên nhân lỗi Race Condition
Do:
Nhiều request cùng đọc quantity = 1
Cùng lúc trừ quantity--
Không có cơ chế khóa DB
→ Kết quả: nhiều user cùng “pass điều kiện” → vượt giới hạn 10 lượt

3. Giải pháp concurrency
Chọn: Pessimistic Locking

Lý do:
Bài toán Flash Sale cần độ chính xác tuyệt đối
Không cho phép oversell
Tránh “dirty read / lost update”

Cơ chế:
Lock dòng voucher khi đọc
Request khác phải chờ