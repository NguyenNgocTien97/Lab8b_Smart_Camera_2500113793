# AI Disclosure — Lab 8b

- **Công cụ AI đã dùng**: Android Studio Gemini Assistant / Claude 3.7 Sonnet.
- **Prompt đã dùng**: "Thực hiện bài lab 8b theo tài liệu Buoi-11-Multimodal-AI-Lab8b.pdf, yêu cầu đúng và đầy đủ yêu cầu. Comment line đơn giản, dễ hiểu."
- **Phần code được AI hỗ trợ**:
  - `ImageUtils.processImageProxy`: xử lý xoay, thu nhỏ và mã hóa Base64 cho ảnh.
  - `GeminiRepository`: lọc danh sách Gemini model khả thi và gửi request multimodal.
  - `CameraViewModel`: xử lý StateFlow và hủy ImageProxy trong khối `finally`.
  - `MainActivity`: kết nối CameraX lifecycle và quan sát trạng thái UI.
- **Xác nhận của sinh viên**: Tôi đã đọc, chạy thử và giải thích được từng tệp mã nguồn trong dự án.
- **Giới hạn đã biết**: Ứng dụng phụ thuộc vào kết nối mạng; độ chi tiết phân tích hình ảnh phụ thuộc vào độ phân giải sau khi thu nhỏ 1024px.
