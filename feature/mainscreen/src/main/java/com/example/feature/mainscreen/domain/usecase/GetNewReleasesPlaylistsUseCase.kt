package com.example.feature.mainscreen.domain.usecase

import com.example.feature.mainscreen.domain.repository.PlaylistRepository
import com.example.feature.mainscreen.domain.model.Playlist
import javax.inject.Inject

class GetNewReleasesPlaylistsUseCase @Inject constructor(
    private val playlistRepository: PlaylistRepository
){
    suspend operator fun invoke(): Result<List<Playlist>> {
        return playlistRepository.getNewReleasesPlaylist()
    }
}