package vn.edu.vlsc.lab8b.data.model

import com.google.gson.annotations.SerializedName

// Cấu trúc request gửi lên Gemini REST API
data class GeminiRequest(
    @SerializedName("system_instruction")
    val systemInstruction: Content? = null,
    val contents: List<Content>
)

// Chứa danh sách các phần tử dữ liệu (văn bản, hình ảnh)
data class Content(
    val parts: List<Part>
)

// Mỗi phần tử có thể là văn bản hoặc ảnh Base64
data class Part(
    val text: String? = null,
    @SerializedName("inline_data")
    val inlineData: InlineData? = null
)

// Dữ liệu hình ảnh mã hóa Base64 gửi kèm MIME type
data class InlineData(
    @SerializedName("mime_type")
    val mimeType: String,
    val data: String
)

// Phản hồi trả về từ Gemini API
data class GeminiResponse(
    val candidates: List<Candidate>? = null
)

// Kết quả dự đoán từ mô hình
data class Candidate(
    val content: Content? = null
)

// Phản hồi danh sách các model khả thi từ API
data class GeminiModelsResponse(
    val models: List<GeminiModelInfo>? = null
)

// Thông tin chi tiết của từng Gemini Model
data class GeminiModelInfo(
    val name: String? = null,
    val displayName: String? = null,
    val supportedGenerationMethods: List<String>? = null
)
