package com.example.feature.mainscreen.data

import com.example.core.network.api.Artwork
import com.example.core.network.api.PlaylistResponse
import com.example.core.network.api.TrackResponse
import com.example.feature.mainscreen.domain.model.Playlist
import com.example.feature.mainscreen.domain.model.Track


fun PlaylistResponse.toDomain(): Playlist {
    return Playlist(
        playListId = playListId,
        playListName = playListName,
        isPrivate = isPrivate,
        photoUrl = artwork?.size1000x1000,
        tracks = tracks?.map { it.toDomain() }
    )
}

fun TrackResponse.toDomain(): Track {
    return Track(
        trackId = trackId,
        title = title,
        description = description,
        genre = genre,
        duration = duration,
        photoUrl = artwork?.size1000x1000
    )
}
