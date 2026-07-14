package com.example.feature.mainscreen.domain.model

data class Track(
    val trackId: Long,
    val title: String,
    val description: String?,
    val genre: String,
    val duration: Int,
    val photoUrl: String?,
)