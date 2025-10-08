package com.example.Movie.Management.repositories;

import com.example.Movie.Management.models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
}
