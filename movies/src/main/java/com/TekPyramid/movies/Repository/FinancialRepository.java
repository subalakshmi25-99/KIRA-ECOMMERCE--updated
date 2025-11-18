package com.TekPyramid.movies.Repository;

import com.TekPyramid.movies.Entity.Financial;
import com.TekPyramid.movies.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FinancialRepository extends JpaRepository<Financial, Integer> {
}
