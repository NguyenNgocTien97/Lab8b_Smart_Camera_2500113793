package vn.edu.vlsc.lab8b.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

// Singleton khởi tạo Retrofit và OkHttpClient
object RetrofitClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    // Chỉ log ở mức BASIC để tránh in toàn bộ chuỗi Base64 của ảnh ra Logcat
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    // Cấu hình OkHttpClient với thời gian chờ phản hồi mạng
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    // Khởi tạo Retrofit service dùng chung toàn ứng dụng
    val geminiApiService: GeminiApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GeminiApiService::class.java)
    }
}
