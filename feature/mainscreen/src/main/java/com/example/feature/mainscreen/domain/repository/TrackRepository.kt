package com.example.feature.mainscreen.domain.repository

import com.example.feature.mainscreen.domain.model.Track

interface TrackRepository {

    suspend fun getTrendingTrack(): Result<List<Track>>

}