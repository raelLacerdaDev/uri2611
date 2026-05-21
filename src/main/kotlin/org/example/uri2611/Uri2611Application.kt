package org.example.uri2611



import org.example.uri2611.services.MovieService
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class Uri2611Application(val movieService: MovieService) : CommandLineRunner {
    override fun run(vararg args: String) {

        val movies = movieService.findByGenre(3)

        for (movie in movies) {
            println(movie)
        }


    }
}

fun main(args: Array<String>) {
    runApplication<Uri2611Application>(*args)
}
