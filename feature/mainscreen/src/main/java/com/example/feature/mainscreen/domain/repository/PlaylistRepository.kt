package com.example.feature.mainscreen.domain.repository

import com.example.feature.mainscreen.domain.model.Playlist

interface PlaylistRepository{

    suspend fun getTrendingPlaylist(): Result<List<Playlist>>

    suspend fun getNewReleasesPlaylist(): Result<List<Playlist>>

}