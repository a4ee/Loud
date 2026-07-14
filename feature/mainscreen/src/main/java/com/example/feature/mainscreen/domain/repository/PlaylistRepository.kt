package com.example.feature.mainscreen.domain.repository

import com.example.feature.mainscreen.domain.model.Playlist

interface PlaylistRepository{

    fun getTrendingPlaylist(): Result<List<Playlist>>

    fun getNewReleasesPlaylist(): Result<List<Playlist>>

}