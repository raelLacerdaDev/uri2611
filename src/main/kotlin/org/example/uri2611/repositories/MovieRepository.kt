package org.example.uri2611.repositories



import org.example.uri2611.entities.Movie
import org.example.uri2611.projections.MovieMinProjection
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface MovieRepository : JpaRepository<Movie, Long> {
    
    @Query(
        value = """
        SELECT m.id AS id, m.name AS name 
        FROM movies m
        INNER JOIN genres g ON m.id_genres = g.id
        WHERE g.id = :genreId
    """,
        nativeQuery = true
    )
    fun findByGenre(genreId: Long): List<MovieMinProjection>
}