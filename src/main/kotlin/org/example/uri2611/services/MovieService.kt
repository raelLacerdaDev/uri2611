package org.example.uri2611.services


import org.example.uri2611.dtos.MovieMinDto
import org.example.uri2611.repositories.MovieRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional


@Service
class MovieService (private val movieRepository: MovieRepository) {
    @Transactional
    fun findByGenre(genreId: Long): List<MovieMinDto> {
        return movieRepository.findByGenre(genreId).map { projection ->
            MovieMinDto(
                projection.id,
                projection.name,
            )
        }
    }
}