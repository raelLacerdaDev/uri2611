package org.example.uri2611.mappers

import org.example.uri2611.dtos.MovieMinDto
import org.example.uri2611.entities.Movie

fun Movie.toMinDto(): MovieMinDto = MovieMinDto(id, name)
