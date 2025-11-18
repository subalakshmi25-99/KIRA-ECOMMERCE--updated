package com.TekPyramid.movies.Controller;

import com.TekPyramid.movies.Entity.Actor;
import com.TekPyramid.movies.Entity.Movie;
import com.TekPyramid.movies.Repository.MovieRepository;
import com.TekPyramid.movies.Response.SuccessResponse;
import com.TekPyramid.movies.Service.MovieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {


    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping("/saveMovie")
    public ResponseEntity<SuccessResponse> saveMovie(@RequestBody Movie movie) {
        Movie saved = movieService.saveMovie(movie);
        SuccessResponse response = SuccessResponse.builder()
                .message("Movie saved successfully")
                .error(false)
                .httpStatus(HttpStatus.CREATED)
                .data(saved)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/save-all")
    public ResponseEntity<SuccessResponse> saveAllMovies(@RequestBody List<Movie> movies) {
        List<Movie> saved = movieService.saveAllMovies(movies);
        SuccessResponse response = SuccessResponse.builder()
                .message("All movies saved successfully")
                .error(false)
                .httpStatus(HttpStatus.CREATED)
                .data(saved)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/get-all")
    public ResponseEntity<SuccessResponse> getAllMovies() {
        List<Movie> movies = movieService.getAllMovies();
        SuccessResponse response = SuccessResponse.builder()
                .message("Movies retrieved successfully")
                .error(false)
                .httpStatus(HttpStatus.OK)
                .data(movies)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<SuccessResponse> getMovieById(@PathVariable Integer id) {
        Movie movie = movieService.getMovieById(id);
        SuccessResponse response = SuccessResponse.builder()
                .message(movie != null ? "Movie found" : "Movie not found")
                .error(movie == null)
                .httpStatus(movie != null ? HttpStatus.OK : HttpStatus.NOT_FOUND)
                .data(movie)
                .build();
        return ResponseEntity.status(response.getHttpStatus()).body(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SuccessResponse> updateMovie(@PathVariable Integer id, @RequestBody Movie movie) {
        Movie updated = movieService.updateMovie(id, movie);
        SuccessResponse response = SuccessResponse.builder()
                .message(updated != null ? "Movie updated" : "Movie not found")
                .error(updated == null)
                .httpStatus(updated != null ? HttpStatus.OK : HttpStatus.NOT_FOUND)
                .data(updated)
                .build();
        return ResponseEntity.status(response.getHttpStatus()).body(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<SuccessResponse> deleteMovie(@PathVariable Integer id) {
        movieService.deleteMovie(id);
        SuccessResponse response = SuccessResponse.builder()
                .message("Movie deleted successfully with ID " + id)
                .error(false)
                .httpStatus(HttpStatus.OK)
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }

    // 👉 API to fetch all actors for a given movie title
    @GetMapping("/actors/{title}")
    public ResponseEntity<SuccessResponse> getActorsByMovieTitle(@PathVariable String title) {
        List<Actor> actors = movieService.getActorsByMovieTitle(title);

        SuccessResponse response = SuccessResponse.builder()
                .message("Actors fetched successfully for movie: " + title)
                .error(false)
                .httpStatus(HttpStatus.OK)
                .data(actors)
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
