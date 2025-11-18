package com.TekPyramid.movies.Repository;

import com.TekPyramid.movies.Entity.Actor;
import com.TekPyramid.movies.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActorRepository extends JpaRepository<Actor, Integer> {
}
