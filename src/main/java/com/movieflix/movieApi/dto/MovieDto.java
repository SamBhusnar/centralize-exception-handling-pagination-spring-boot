package com.movieflix.movieApi.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovieDto {
        private Integer movieId;
     @NotBlank(message = "Please provide movie's title !")
    private String title;

    @NotBlank(message = "Please provide movie's director name !")
    private String directorName;

    @NotBlank(message = "Please provide movie's studio name !")
    private String studioName;

    private Set<String> movieCasts;

    @NotNull(message = "Please provide movie's release year !")
    private  Integer releaseYear;

    @NotBlank(message = "Please provide movie's poster !")
    private String poster;
    @NotBlank(message = "Please provide  poster url !")
    private String posterUrl;
}
