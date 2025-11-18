package com.TekPyramid.movies.Service;

import com.TekPyramid.movies.Entity.Actor;
import com.TekPyramid.movies.Entity.Movie;

import java.util.List;

public interface MovieService {
    List<Movie> getAllMovies();
    Movie getMovieById(Integer id);
    Movie saveMovie(Movie movie);
    List<Movie> saveAllMovies(List<Movie> movies);
    Movie updateMovie(Integer id, Movie movie);
    void deleteMovie(Integer id);

    // 👉 New method to fetch actors by movie title
    List<Actor> getActorsByMovieTitle(String title);
}
