package com.example.feature.mainscreen.domain.usecase

import com.example.feature.mainscreen.domain.model.Track
import com.example.feature.mainscreen.domain.repository.TrackRepository
import javax.inject.Inject

class GetTrendingTracksUseCase @Inject constructor(
    private val trackRepository: TrackRepository
) {
    suspend operator fun invoke(): Result<List<Track>>  {
        return trackRepository.getTrendingTrack()
    }
}