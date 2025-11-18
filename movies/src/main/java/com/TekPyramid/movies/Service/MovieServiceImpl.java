package com.TekPyramid.movies.Service;

import com.TekPyramid.movies.Entity.Actor;
import com.TekPyramid.movies.Entity.Language;
import com.TekPyramid.movies.Entity.Movie;
import com.TekPyramid.movies.Repository.ActorRepository;
import com.TekPyramid.movies.Repository.LanguageRepository;
import com.TekPyramid.movies.Repository.MovieRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@CacheConfig(cacheNames = "movies") // ✅ Default cache name for this service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final LanguageRepository languageRepository;
    private final ActorRepository actorRepository;

    public MovieServiceImpl(MovieRepository movieRepository,
                            LanguageRepository languageRepository,
                            ActorRepository actorRepository) {
        this.movieRepository = movieRepository;
        this.languageRepository = languageRepository;
        this.actorRepository = actorRepository;
    }

    // ✅ Cache all movies list
    @Override
    @Cacheable(value = "moviesList")
    public List<Movie> getAllMovies() {
        System.out.println("Fetching all movies from DB..."); // visible only on first call
        return movieRepository.findAll();
    }

    // ✅ Cache movie by ID
    @Override
    @Cacheable(value = "movie", key = "#id")
    public Movie getMovieById(Integer id) {
        System.out.println("Fetching movie " + id + " from DB...");
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }

    // ✅ Save movie safely with detached entity handling
    @Override
    @Transactional
    @CachePut(value = "movie", key = "#result.movieId")
    public Movie saveMovie(Movie movie) {
        System.out.println("Saving movie to DB and cache...");

        // 🔹 Handle existing Language
        if (movie.getLanguage() != null && movie.getLanguage().getLanguageId() != null) {
            Language existingLang = languageRepository.findById(movie.getLanguage().getLanguageId())
                    .orElseThrow(() -> new RuntimeException("Language not found"));
            movie.setLanguage(existingLang);
        }

        // 🔹 Handle existing Actors
        if (movie.getActors() != null && !movie.getActors().isEmpty()) {
            List<Actor> attachedActors = new ArrayList<>();
            for (Actor a : movie.getActors()) {
                if (a.getActorId() != null) {
                    Actor existingActor = actorRepository.findById(a.getActorId())
                            .orElseThrow(() -> new RuntimeException("Actor not found with ID: " + a.getActorId()));
                    attachedActors.add(existingActor);
                } else {
                    attachedActors.add(a); // New actor
                }
            }
            movie.setActors(attachedActors);
        }

        // 🔹 Ensure Financial has back reference
        if (movie.getFinancial() != null) {
            movie.getFinancial().setMovie(movie);
        }

        return movieRepository.save(movie);
    }

    // ✅ Save all movies — clears cache so new data gets reloaded next time
    @Override
    @CacheEvict(value = "moviesList", allEntries = true)
    public List<Movie> saveAllMovies(List<Movie> movies) {
        System.out.println("Saving multiple movies and clearing movie list cache...");
        return movieRepository.saveAll(movies);
    }

    // ✅ Update movie and refresh its cache
    @Override
    @Transactional
    @CachePut(value = "movie", key = "#id")
    public Movie updateMovie(Integer id, Movie movie) {
        System.out.println("Updating movie " + id + " in DB and cache...");
        Movie existing = getMovieById(id);
        existing.setTitle(movie.getTitle());
        existing.setIndustry(movie.getIndustry());
        existing.setReleaseYear(movie.getReleaseYear());
        existing.setImdbRating(movie.getImdbRating());
        existing.setStudio(movie.getStudio());

        // 🔹 Update relationships
        if (movie.getLanguage() != null && movie.getLanguage().getLanguageId() != null) {
            Language lang = languageRepository.findById(movie.getLanguage().getLanguageId())
                    .orElseThrow(() -> new RuntimeException("Language not found"));
            existing.setLanguage(lang);
        }

        if (movie.getActors() != null && !movie.getActors().isEmpty()) {
            List<Actor> updatedActors = new ArrayList<>();
            for (Actor a : movie.getActors()) {
                if (a.getActorId() != null) {
                    Actor existingActor = actorRepository.findById(a.getActorId())
                            .orElseThrow(() -> new RuntimeException("Actor not found with ID: " + a.getActorId()));
                    updatedActors.add(existingActor);
                } else {
                    updatedActors.add(a);
                }
            }
            existing.setActors(updatedActors);
        }

        if (movie.getFinancial() != null) {
            movie.getFinancial().setMovie(existing);
            existing.setFinancial(movie.getFinancial());
        }

        return movieRepository.save(existing);
    }

    // ✅ Delete movie from DB and cache
    @Override
    @CacheEvict(value = "movie", key = "#id")
    public void deleteMovie(Integer id) {
        System.out.println("Deleting movie " + id + " and evicting cache...");
        movieRepository.deleteById(id);
    }

    // ✅ Clear all caches manually (optional endpoint)
    @CacheEvict(allEntries = true)
    public void clearCache() {
        System.out.println("All Redis caches cleared!");
    }

    // ✅ Cache actors by movie title
    @Override
    @Cacheable(value = "actorsByMovie", key = "#title")
    public List<Actor> getActorsByMovieTitle(String title) {
        System.out.println("Fetching actors for movie: " + title + " from DB...");
        return movieRepository.findActorsByMovieTitle(title);
    }
}
