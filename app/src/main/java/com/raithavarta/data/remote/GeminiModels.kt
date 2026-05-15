package com.raithavarta.data.remote

data class GeminiRequest(val contents: List<GeminiContent>)
data class GeminiContent(val parts: List<GeminiPart>)
data class GeminiPart(val text: String? = null, val inlineData: GeminiInlineData? = null)
data class GeminiInlineData(val mimeType: String, val data: String)
data class GeminiResponse(val candidates: List<GeminiCandidate> = emptyList())
data class GeminiCandidate(val content: GeminiContent? = null)
