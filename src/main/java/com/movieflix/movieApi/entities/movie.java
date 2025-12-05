package com.movieflix.movieApi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "movies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer movieId;
    @Column(nullable = false,length = 200)
    @NotBlank(message = "Please provide movie's title !")
    private String title;
    @Column(nullable = false)
    @NotBlank(message = "Please provide movie's director name !")
    private String directorName;
    @Column(nullable = false)
    @NotBlank(message = "Please provide movie's studio name !")
    private String studioName;
    @ElementCollection
    @CollectionTable(name = "movie_casts",joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "cast_name")
    private Set<String> movieCasts;
    @Column(nullable = false)
    @NotNull(message = "Please provide movie's release year !")
    private  Integer releaseYear;
    @Column(nullable = false)
    @NotBlank(message = "Please provide movie's poster !")
    private String poster;
}
