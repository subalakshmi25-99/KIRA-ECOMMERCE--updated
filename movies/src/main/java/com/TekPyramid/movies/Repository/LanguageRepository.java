package com.TekPyramid.movies.Repository;

import com.TekPyramid.movies.Entity.Language;
import com.TekPyramid.movies.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LanguageRepository extends JpaRepository<Language, Integer> {
}
