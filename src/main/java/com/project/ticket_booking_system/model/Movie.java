package com.project.ticket_booking_system.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int movieId;
    private  String movieName;
    private  Integer movieDurationInMinutes;

//    public Movie(int id, String movieName, String movieDuration) {
//        this.movieId = id;
//        this.movieName = movieName;
//        this.movieDurationInMinutes = movieDuration;
//    }
//
//    public int getMovieId() {
//        return movieId;
//    }
//
//    public String getMovieName() {
//        return movieName;
//    }
//
//    public String getMovieDurationInMinutes() {
//        return movieDurationInMinutes;
//    }
}
