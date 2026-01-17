package com.axeltadjounteu.blocnote.model

data class Note(
        val id: String,
        val title: String,
        val content: String,
        val timestamp: Long,
        val color: Int = 0xFF161B22.toInt(), // Default to CardBackground
        val isFavorite: Boolean = false
)
