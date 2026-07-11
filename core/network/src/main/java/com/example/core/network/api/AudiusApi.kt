package com.example.core.network.api

import retrofit2.http.GET

interface AudiusApi {

    @GET("/playlists/trending")
    suspend fun getTrendingPlaylist(): TrendingPlaylistResponse

}