package com.example.feature.mainscreen.data

import com.example.core.network.api.AudiusApi
import com.example.feature.mainscreen.domain.model.Playlist
import com.example.feature.mainscreen.domain.repository.PlaylistRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.lang.Exception
import javax.inject.Inject

class PlaylistRepositoryImpl @Inject constructor(
    private val audiusApi: AudiusApi
): PlaylistRepository {


    override suspend fun getTrendingPlaylist(): Result<List<Playlist>> = withContext(Dispatchers.IO) {
        try {
            val playlists = audiusApi.getTrendingPlaylist().data.map { it.toDomain() }
            Result.success(playlists)
        } catch (e: Exception) {
            Result.failure(exception = e)
        }
    }
    override suspend fun getNewReleasesPlaylist(): Result<List<Playlist>> = withContext(Dispatchers.IO){
        try {
            val playlists = audiusApi.getNewReleasesPlaylist().data.map { it.toDomain() }
            Result.success(playlists)
        } catch (e: Exception) {
            Result.failure(exception = e)
        }
    }


}