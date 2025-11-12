package com.jsp.Movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Movie.Entity.Movie;

public interface Movie_Repository extends JpaRepository<Movie, Long> {

}
