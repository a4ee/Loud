package com.example.feature.mainscreen.data

import com.example.core.network.api.AudiusApi
import com.example.feature.mainscreen.domain.model.Track
import com.example.feature.mainscreen.domain.repository.TrackRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.lang.Exception
import javax.inject.Inject

class TrackRepositoryImpl @Inject constructor(
    private val audiusApi: AudiusApi
): TrackRepository {

    override suspend fun getTrendingTrack(): Result<List<Track>> = withContext(Dispatchers.IO){
        try {
            val playlists = audiusApi.getTrendingTrack().data.map { it.toDomain() }
            Result.success(playlists)
        } catch (e: Exception) {
            Result.failure(exception = e)
        }
    }


}