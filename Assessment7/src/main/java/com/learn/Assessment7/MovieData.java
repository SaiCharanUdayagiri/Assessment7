package com.learn.Assessment7;

import java.util.ArrayList;
import java.util.List;
 
public class MovieData {
    public static List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<>();
        
        movies.add(new Movie("M101", "Glass Onion", "Thriller", 2022, 139, 8.5, 4100900));
        movies.add(new Movie("M102", "Avengers Endgame", "Action", 2019, 181, 8.4, 7200000));
        movies.add(new Movie("M103", "The Hangover", "Comedy", 2009, 100, 7.8, 1500000));
        movies.add(new Movie("M104", "RRR", "Action", 2022, 187, 8.7, 5400000));
        movies.add(new Movie("M105", "Joker", "Drama", 2019, 122, 8.5, 3900000));
        movies.add(new Movie("M106", "Pushpa", "Action", 2021, 179, 7.9, 3100000));
        
        return movies;
    }
}
 