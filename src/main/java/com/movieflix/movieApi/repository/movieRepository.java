package com.movieflix.movieApi.repository;

import com.movieflix.movieApi.entities.movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface movieRepository extends JpaRepository<movie, Integer> {

}
