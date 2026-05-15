package com.raithavarta.data.repository

import android.util.Base64
import com.raithavarta.BuildConfig
import com.raithavarta.data.local.dao.ExpertQueryDao
import com.raithavarta.data.local.dao.TipCardDao
import com.raithavarta.data.local.entity.ExpertQuery
import com.raithavarta.data.remote.GeminiApiService
import com.raithavarta.data.remote.GeminiContent
import com.raithavarta.data.remote.GeminiInlineData
import com.raithavarta.data.remote.GeminiPart
import com.raithavarta.data.remote.GeminiRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/** Central Gemini boundary for text tips, leaf-image analysis, and safe offline fallbacks. */
@Singleton
class GeminiRepository @Inject constructor(
    private val apiService: GeminiApiService,
    private val tipCardDao: TipCardDao,
    private val expertQueryDao: ExpertQueryDao
) {
    suspend fun generateFlashTip(advisoryText: String): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val prompt = """
                Convert this KVK advisory into ONE actionable tip (max 2 sentences) for a farmer.
                Add an ACTION verb. Translate to Kannada. Return English first, then Kannada.

                Advisory:
                $advisoryText
            """.trimIndent()
            callGemini(listOf(GeminiPart(text = prompt)))
        }.recoverCatching { error ->
            val latest = tipCardDao.getLatest()
            if (latest != null) "${latest.titleEn}\n${latest.descriptionEn}\n\n${latest.titleKn}\n${latest.descriptionKn}" else throw error
        }
    }

    suspend fun analyzeLeafDisease(imagePath: String): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val imageFile = File(imagePath)
            val encodedImage = Base64.encodeToString(imageFile.readBytes(), Base64.NO_WRAP)
            val response = callGemini(listOf(
                GeminiPart(text = "Analyze this leaf image. Identify disease/pest. Suggest organic + chemical treatment. Reply in simple Kannada + English. Add a line to confirm with nearest KVK before spraying."),
                GeminiPart(inlineData = GeminiInlineData(mimeType = guessMimeType(imageFile), data = encodedImage))
            ))
            expertQueryDao.insert(ExpertQuery(imagePath = imagePath, aiResponse = response, timestamp = System.currentTimeMillis()))
            response
        }.recoverCatching { error ->
            val fallback = "Image analysis is unavailable offline. Please show the leaf to your nearest KVK expert before spraying.\n\nಚಿತ್ರ ವಿಶ್ಲೇಷಣೆ ಆಫ್‌ಲೈನ್‌ನಲ್ಲಿ ಲಭ್ಯವಿಲ್ಲ. ಸಿಂಪಡಿಸುವ ಮೊದಲು ಹತ್ತಿರದ KVK ತಜ್ಞರಿಗೆ ಎಲೆ ತೋರಿಸಿ."
            expertQueryDao.insert(ExpertQuery(imagePath = imagePath, aiResponse = fallback, timestamp = System.currentTimeMillis()))
            if (BuildConfig.GEMINI_API_KEY.isBlank()) fallback else throw error
        }
    }

    suspend fun dailyPersonalizedTip(district: String, crop: String, weather: String): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            callGemini(listOf(GeminiPart(text = "Create one daily personalized farming tip for District: $district, Crop: $crop, Weather: $weather. Keep within 2 sentences and include Kannada translation.")))
        }
    }

    private suspend fun callGemini(parts: List<GeminiPart>): String {
        require(BuildConfig.GEMINI_API_KEY.isNotBlank()) { "Gemini API key is missing. Add GEMINI_API_KEY to gradle.properties." }
        val response = apiService.generateContent(BuildConfig.GEMINI_API_KEY, GeminiRequest(listOf(GeminiContent(parts))))
        return response.candidates.firstOrNull()?.content?.parts?.mapNotNull { it.text }?.joinToString("\n")?.takeIf { it.isNotBlank() }
            ?: error("Gemini returned an empty response.")
    }

    private fun guessMimeType(file: File): String = when (file.extension.lowercase()) {
        "png" -> "image/png"
        "webp" -> "image/webp"
        else -> "image/jpeg"
    }
}
