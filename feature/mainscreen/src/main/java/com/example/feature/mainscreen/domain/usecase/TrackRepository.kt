package com.example.feature.mainscreen.domain.usecase

import com.example.feature.mainscreen.domain.model.Track

interface TrackRepository {

    fun getTrendingTrack(): Result<List<Track>>

}