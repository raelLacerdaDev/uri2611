package org.example.uri2611.repositories

import org.example.uri2611.entities.Genre
import org.springframework.data.jpa.repository.JpaRepository

interface GenreRepository : JpaRepository<Genre, Long>