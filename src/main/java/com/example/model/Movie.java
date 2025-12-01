package com.example.model;
import javax.persistence.*;
import java.util.HashMap;

@Entity
@Table(name="movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="title")
    private String title;

    @Column(name="director")
    private String director;

    @Column(name="year")
    private int year;

    @Column(name="genre")
    private String genre;

    @Column(name="rating")
    private double rating;
    public Movie(){

    }
    public Movie(String title, String director, int year, String genre, double rating){
        this.title = title;
        this.director = director;
        this.year = year;
        this.genre = genre;
        setRating(rating);
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if(rating<0 || rating>10){
            throw new IllegalStateException("Рейтинг должен быть от 0 до 10");
        }
        this.rating = rating;
    }
}
