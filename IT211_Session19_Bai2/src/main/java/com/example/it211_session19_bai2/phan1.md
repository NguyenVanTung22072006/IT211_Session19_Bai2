# Phần 1 - Phân tích logic

## Lỗ hổng 1: HARDCODED_SECRET_KEY

Secret Key được ghi trực tiếp trong mã nguồn nên rất dễ bị lộ. Nếu kẻ tấn công biết được khóa này, họ có thể tự tạo JWT giả mạo (ví dụ tài khoản admin) và hệ thống vẫn chấp nhận token đó.

## Lỗ hổng 2: ACCESS_TOKEN_EXPIRATION_DAYS = 30

Access Token có thời gian sống tới 30 ngày, quá dài so với yêu cầu bảo mật. Nếu token bị đánh cắp, kẻ tấn công có thể sử dụng trong suốt 30 ngày mà không cần đăng nhập lại.

## Hậu quả

* Giả mạo người dùng hoặc quản trị viên.
* Truy cập trái phép vào hệ thống.
* Đánh cắp hoặc thay đổi dữ liệu quan trọng.
* Tăng nguy cơ thiệt hại tài chính và mất an toàn thông tin.

=> Cần lưu Secret Key ở biến môi trường và giảm thời gian sống của Access Token xuống khoảng 15 phút để tăng bảo mật.
