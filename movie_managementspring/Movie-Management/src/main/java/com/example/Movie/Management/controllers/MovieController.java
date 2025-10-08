package com.example.Movie.Management.controllers;

import com.example.Movie.Management.models.Movie;
import com.example.Movie.Management.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class MovieController {
    @Autowired
    private MovieRepository movieRepository;

   @GetMapping
    public List<Movie> getMovies() {
        return movieRepository.findAll();
   }

   @GetMapping("/{id}")
    public Movie getMovie(@PathVariable int id) {
        return movieRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Movie createMovie(@RequestBody Movie movie) {
       return movieRepository.save(movie);
    }

    @PutMapping("/{id}")
    public Movie updateMovie(@PathVariable int id, @RequestBody Movie movie) {
       movie.setId(id);
       return movieRepository.save(movie);
    }

    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable int id) {
       movieRepository.deleteById(id);
    }

}
