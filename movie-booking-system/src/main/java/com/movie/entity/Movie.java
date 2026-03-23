package com.movie.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String genre;

    @ManyToMany(mappedBy = "movies")
    private Set<Theater> theaters = new HashSet<>();

    // Constructors
    public Movie() {}
    public Movie(String name, String genre) {
        this.name = name;
        this.genre = genre;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public Set<Theater> getTheaters() { return theaters; }
    public void setTheaters(Set<Theater> theaters) { this.theaters = theaters; }
}