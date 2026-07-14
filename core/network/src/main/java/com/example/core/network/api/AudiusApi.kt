package com.example.core.network.api

import retrofit2.http.GET

interface AudiusApi {

    @GET("/playlists/trending")
    suspend fun getTrendingPlaylist(): PlaylistsResponse

    @GET("/playlists/new-releases")
    suspend fun getNewReleasesPlaylist(): PlaylistsResponse

    @GET("/tracks/trending/winners")
    suspend fun getTrendingTrack(): TracksResponse
}