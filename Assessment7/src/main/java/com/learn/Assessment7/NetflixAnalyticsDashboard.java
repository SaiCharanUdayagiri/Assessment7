package com.learn.Assessment7;

import java.util.*;
import java.util.stream.Collectors;
 
public class NetflixAnalyticsDashboard {
 
    public static void main(String[] args) {
 
        List<Movie> movies = MovieData.getMovies();
        List<UserWatching> watchingList =
                UserWatchingData.getWatchingData();
 
        Scanner scanner = new Scanner(System.in);
 
        System.out.println(
                "=== WELCOME TO THE NETFLIX ANALYTICS DASHBOARD ===");
 
        while (true) {
 
            System.out.println("\nSelect an operation (1-18) or 0 to Exit:");
 
            System.out.println("1. High Rated Movies");
            System.out.println("2. Filter Movies by Genre");
            System.out.println("3. Total Movie Count");
            System.out.println("4. Sort Movies by Rating");
            System.out.println("5. Filter Movies by Year");
            System.out.println("6. System Average Rating");
            System.out.println("7. Genre Distribution Map");
            System.out.println("8. Top Most Watched Movies");
            System.out.println("9. Genre Wise Average Rating");
            System.out.println("10. Filter Movies by Duration");
            System.out.println("11. Filter Movies by View Count");
            System.out.println("12. Longest Movie In Each Genre");
            System.out.println("13. Total Audience Completion");
            System.out.println("14. Trending Catalog Items");
            System.out.println("15. Unwatched Recommendations");
            System.out.println("16. High Views Low Ratings");
            System.out.println("17. Group Content by Genre");
            System.out.println("18. Generate Final Global Report");
 
            System.out.print("Enter choice: ");
 
            int choice;
 
            try {
 
                choice = scanner.nextInt();
                scanner.nextLine();
 
                switch (choice) {
 
                    case 1:
 
                        System.out.println(
                                "\n--- HIGH RATED MOVIES ---");
 
                        movies.stream()
                                .filter(movie ->
                                        movie.getRating() >= 8.0)
                                .forEach(movie ->
                                        System.out.println(
                                                movie.getTitle()
                                                        + " -> "
                                                        + movie.getRating()));
 
                        break;
 
                    case 2:
 
                        System.out.print("Enter genre: ");
                        String inputGenre = scanner.nextLine();
 
                        System.out.println(
                                "\n--- MOVIES IN GENRE: "
                                        + inputGenre + " ---");
 
                        movies.stream()
                                .filter(movie ->
                                        movie.getGenre()
                                                .equalsIgnoreCase(
                                                        inputGenre))
                                .forEach(movie ->
                                        System.out.println(
                                                movie.getTitle()));
 
                        break;
 
                    case 3:
 
                        System.out.println(
                                "\n--- TOTAL MOVIES ---");
 
                        long totalMovies =
                                movies.stream().count();
 
                        System.out.println(
                                "Total Movies in Catalog: "
                                        + totalMovies);
 
                        break;
 
                    case 4:
 
                        System.out.println(
                                "\n--- MOVIES SORTED BY RATING ---");
 
                        movies.stream()
                                .sorted(Comparator.comparing(
                                        Movie::getRating)
                                        .reversed())
                                .forEach(movie ->
                                        System.out.println(
                                                movie.getTitle()
                                                        + " -> "
                                                        + movie.getRating()));
 
                        break;
 
                    case 5:
 
                        System.out.print(
                                "Enter release year baseline: ");
 
                        int inputYear = scanner.nextInt();
 
                        System.out.println(
                                "\n--- MOVIES RELEASED AFTER "
                                        + inputYear + " ---");
 
                        movies.stream()
                                .filter(movie ->
                                        movie.getReleaseYear()
                                                > inputYear)
                                .forEach(movie ->
                                        System.out.println(
                                                movie.getTitle()));
 
                        break;
 
                    case 6:
 
                        System.out.println(
                                "\n--- AVERAGE MOVIE RATING ---");
 
                        double average =
                                movies.stream()
                                        .mapToDouble(
                                                Movie::getRating)
                                        .average()
                                        .orElse(0);
 
                        System.out.println(
                                "Average Rating: "
                                        + average);
 
                        break;
 
                    case 7:
 
                        System.out.println(
                                "\n--- GENRE DISTRIBUTION ---");
 
                        Map<String, Long> genreCount =
                                movies.stream()
                                        .collect(Collectors.groupingBy(
                                                Movie::getGenre,
                                                Collectors.counting()));
 
                        genreCount.forEach((genre, count) ->
                                System.out.println(
                                        genre + " : " + count));
 
                        break;
 
                    case 8:
 
                        System.out.print(
                                "How many top-viewed items: ");
 
                        int limitCount = scanner.nextInt();
 
                        System.out.println(
                                "\n--- TOP WATCHED MOVIES ---");
 
                        movies.stream()
                                .sorted(Comparator.comparing(
                                        Movie::getViews)
                                        .reversed())
                                .limit(limitCount)
                                .forEach(movie ->
                                        System.out.println(
                                                movie.getTitle()
                                                        + " -> "
                                                        + movie.getViews()));
 
                        break;
 
                    case 9:
 
                        System.out.println(
                                "\n--- GENRE WISE AVERAGE RATING ---");
 
                        Map<String, Double> genreAvg =
                                movies.stream()
                                        .collect(Collectors.groupingBy(
                                                Movie::getGenre,
                                                Collectors.averagingDouble(
                                                        Movie::getRating)));
 
                        genreAvg.forEach((genre, avg) ->
                                System.out.println(
                                        genre + " -> " + avg));
 
                        break;
 
                    case 10:
 
                        System.out.print(
                                "Enter minimum duration: ");
 
                        int minDur = scanner.nextInt();
 
                        System.out.print(
                                "Enter maximum duration: ");
 
                        int maxDur = scanner.nextInt();
 
                        System.out.println(
                                "\n--- MOVIES BETWEEN DURATIONS ---");
 
                        movies.stream()
                                .filter(movie ->
                                        movie.getDuration() >= minDur
                                                &&
                                                movie.getDuration() <= maxDur)
                                .forEach(movie ->
                                        System.out.println(
                                                movie.getTitle()));
 
                        break;
 
                    case 11:
 
                        System.out.print(
                                "Enter minimum views: ");
 
                        long viewFloor = scanner.nextLong();
 
                        System.out.println(
                                "\n--- MOVIES WITH HIGH VIEWS ---");
 
                        movies.stream()
                                .filter(movie ->
                                        movie.getViews() > viewFloor)
                                .forEach(movie ->
                                        System.out.println(
                                                movie.getTitle()));
 
                        break;
 
                    case 12:
 
                        System.out.println(
                                "\n--- LONGEST MOVIE IN EACH GENRE ---");
 
                        Map<String, Optional<Movie>> longest =
                                movies.stream()
                                        .collect(Collectors.groupingBy(
                                                Movie::getGenre,
                                                Collectors.maxBy(
                                                        Comparator.comparing(
                                                                Movie::getDuration))));
 
                        longest.forEach((genre, movie) ->
                                System.out.println(
                                        genre + " -> "
                                                + (movie.isPresent()
                                                ? movie.get().getTitle()
                                                : "N/A")));
 
                        break;
 
                    case 13:
 
                        System.out.print(
                                "Enter completion percentage: ");
 
                        double thresholdPercent =
                                scanner.nextDouble();
 
                        long completedUsers =
                                watchingList.stream()