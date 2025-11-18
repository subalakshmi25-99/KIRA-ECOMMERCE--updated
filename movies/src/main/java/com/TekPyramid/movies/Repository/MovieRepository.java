package com.TekPyramid.movies.Repository;

import com.TekPyramid.movies.Entity.Actor;
import com.TekPyramid.movies.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    @Query("SELECT m.actors FROM Movie m WHERE m.title = :title")
    List<Actor> findActorsByMovieTitle(@Param("title") String title);
}
