# VLSC Smart Camera — Lab 8b

Ứng dụng Android chụp ảnh bằng CameraX, nén và chuyển đổi ảnh sang định dạng Base64 để gửi kèm câu hỏi tới Google Gemini Multimodal API (`gemini-2.5-flash`) trả về kết quả phân tích nội dung hình ảnh.

- **Sinh viên thực hiện**: Nguyễn Ngọc Tiến
- **MSSV** `2500113793`
- **GitHub Repository**: https://github.com/NguyenNgocTien97/Lab8b_Smart_Camera_2500113793

---

## Cài đặt và cấu hình

1. **Lấy khóa API**:
   - Truy cập [https://aistudio.google.com](https://aistudio.google.com) và tạo khóa Gemini API.

2. **Cấu hình `local.properties`**:
   - Mở tệp `local.properties` ở thư mục gốc project (không commit tệp này):
     ```properties
     GEMINI_API_KEY=KHOA_CUA_BAN
     GEMINI_MODEL=gemini-2.5-flash
     ```

3. **Thực thi ứng dụng**:
   - Chọn **Build → Rebuild Project** trên Android Studio.
   - Chạy ứng dụng trên thiết bị Android thật hoặc máy ảo có hỗ trợ Camera.

---

## Ảnh chụp màn hình minh chứng

| Giao diện chính và xem trước Camera | Kết quả phân tích hình ảnh từ Gemini AI |
| :---: | :---: |
| <img src="screenshots/anh1.png" width="320" alt="Giao diện xem trước CameraX"> | <img src="screenshots/anh2.png" width="320" alt="Kết quả phân tích từ Gemini AI"> |
| *Hình 1: Giao diện khi mở ứng dụng với khung xem trước trực tiếp từ CameraX bên trái, menu chọn Gemini model và ô nhập prompt.* | *Hình 2: Màn hình sau khi bấm chụp ảnh và nhận phản hồi mô tả chi tiết bằng tiếng Việt từ Gemini API.* |

---

## Giới hạn đã biết

- Cần kết nối Internet ổn định để gửi request REST tới Gemini API.
- Ảnh thu nhỏ tối đa `1024px` để tối ưu dung lượng và tránh lỗi payload lớn (HTTP 400).
- Độ chính xác đọc chữ nhỏ hoặc chi tiết phức tạp phụ thuộc vào chất lượng ảnh sau khi thu nhỏ.
