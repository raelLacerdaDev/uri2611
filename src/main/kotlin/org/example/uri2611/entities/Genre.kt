package org.example.uri2611.entities

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import lombok.EqualsAndHashCode

@Entity
@Table(name = "genres")
@EqualsAndHashCode
class Genre(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val description: String,
    @OneToMany(mappedBy = "genre")
    private val _movies: MutableSet<Movie> = mutableSetOf(),
) {
    val movies get() = _movies.toList()
}