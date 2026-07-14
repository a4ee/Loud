package com.example.core.network.api

import com.google.gson.annotations.SerializedName


data class PlaylistsResponse(
    @SerializedName("data")
    val data: List<PlaylistResponse>
)


data class PlaylistResponse(
    @SerializedName("playlist_id")
    val playListId: Long = 0,
    @SerializedName("playlist_name")
    val playListName: String = "",
    @SerializedName("is_private")
    val isPrivate: Boolean = false,
    @SerializedName("artwork")
    val artwork: Artwork? =  null,
    @SerializedName("tracks")
    val tracks: List<TrackResponse>? = emptyList()
)

data class TrackResponse(
    @SerializedName("track_id")
    val trackId: Long = 0,
    @SerializedName("title")
    val title: String = "",
    @SerializedName("description")
    val description: String? = null,
    @SerializedName("genre")
    val genre: String = "",
    @SerializedName("duration")
    val duration: Int = 0,
    @SerializedName("artwork")
    val artwork: Artwork? =  null,
    )

data class Artwork(
    @SerializedName("150x150")
    val size150x150: String? = null,
    @SerializedName("480x480")
    val size480x480: String? = null ,
    @SerializedName("480x480")
    val size1000x1000: String? = null,

)

data class TracksResponse(
    @SerializedName("data")
    val data: List<TrackResponse>
)
