package com.example.myenglishapp.domain.models


data class ParagraphResponse(
    val body: String,
    val words: List<String>,
){
    fun toMap(): MutableMap<String, Any> {
        return mutableMapOf(
            "body" to this.body,
            "words" to this.words
        )
    }
}

data class LegendModel(
    val title: String,
    val image: String,
    val paragraphs: List<ParagraphResponse>
){
    fun toMap(): MutableMap<String, Any> {
        return mutableMapOf(
            "title" to this.title,
            "image" to this.image,
            "paragraphs" to this.paragraphs.map { it.toMap() },
        )
    }
}