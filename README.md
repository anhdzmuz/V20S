# V20S - Soạn sẵn tin nhắn đăng ký gói

App Android đơn giản: bấm 1 nút để mở app Tin nhắn với số **109** và nội dung **V20S** đã điền sẵn.
App không cần quyền gửi SMS; người dùng tự bấm Gửi.

## Lấy file APK (không cần Android Studio)

1. Tạo repo mới trên GitHub, upload toàn bộ thư mục này lên (nhánh `main`).
2. Vào tab **Actions**, chờ job **Build APK** chạy xong (khoảng 3-5 phút).
   Nếu không tự chạy: chọn **Build APK** > **Run workflow**.
3. Mở lần chạy đó, kéo xuống mục **Artifacts**, tải **V20S-apk** (file .zip chứa app-debug.apk).
4. Gửi file APK cho phụ huynh, mở file và cho phép "cài từ nguồn không xác định".

## Đổi cú pháp

Sửa 2 dòng `syntax` và `shortCode` trong
`app/src/main/java/com/phuhuynh/v20s/MainActivity.kt`.
