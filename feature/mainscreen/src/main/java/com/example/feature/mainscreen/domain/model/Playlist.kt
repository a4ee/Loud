package com.example.feature.mainscreen.domain.model


data class Playlist(
    val playListId: Long,
    val playListName: String,
    val isPrivate: Boolean,
    val photoUrl: String?,
    val tracks: List<Track>?
)