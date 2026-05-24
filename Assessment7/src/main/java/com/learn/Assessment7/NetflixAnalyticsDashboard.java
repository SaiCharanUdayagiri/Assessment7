package com.learn.Assessment7;

import java.util.*;
import java.util.stream.Collectors;

public class NetflixAnalyticsDashboard {

	public static void main(String[] args) {

		List<Movie> movies = MovieData.getMovies();
		List<UserWatching> watchingList = UserWatchingData.getWatchingData();
		Scanner scanner = new Scanner(System.in);

		System.out.println("=== WELCOME TO THE NETFLIX ANALYTICS DASHBOARD ===");

		while (true) {
			System.out.println("\nSelect an operation (1-18) or 0 to Exit:");
			System.out.println("1. High Rated Movies              2. Filter Movies by Genre");
			System.out.println("3. Total Movie Count              4. Sort Movies by Rating");
			System.out.println("5. Filter Movies by Year          6. System Average Rating");
			System.out.println("7. Genre Distribution Map         8. Top Most Watched Movies");
			System.out.println("9. Genre Wise Average Rating      10. Filter Movies by Duration");
			System.out.println("11. Filter Movies by View Count   12. Longest Movie In Each Genre");
			System.out.println("13. Total Audience Completion     14. Trending Catalog Items");
			System.out.println("15. Unwatched Recommendations     16. High Views + Low Ratings");
			System.out.println("17. Group Content by Genre        18. Generate Final Global Report");
			System.out.print("Enter choice: ");

			int choice;
			try {
				choice = scanner.nextInt();
				scanner.nextLine(); 
			} catch (InputMismatchException e) {
				System.out.println("Invalid input! Please input a numeric value.");
				scanner.nextLine(); 
				continue;
			}

			if (choice == 0) {
				System.out.println("\n=== EXITING DASHBOARD SYSTEM ===");
				break;
			}

			switch (choice) {
				case 1:
					System.out.print("Enter minimum rating cutoff (e.g., 8.0): ");
					double rateCut = scanner.nextDouble();
					System.out.println("\n--- HIGH RATED MOVIES (> " + rateCut + ") ---");
					movies.stream().filter(movie -> movie.getRating() > rateCut).forEach(System.out::println);
					break;

				case 2:
					System.out.print("Enter target genre (e.g., Action, Drama, Thriller): ");
					String inputGenre = scanner.nextLine();
					System.out.println("\n--- MOVIES IN GENRE: " + inputGenre + " ---");
					movies.stream()
							.filter(movie -> movie.getGenre().equalsIgnoreCase(inputGenre))
							.forEach(movie -> System.out.println(movie.getTitle()));
					break;

				case 3:
					System.out.println("\n--- TOTAL MOVIES ---");
					long totalMovies = movies.stream().count();
					System.out.println("Total Movies in Catalog: " + totalMovies);
					break;

				case 4:
					System.out.println("\n--- MOVIES SORTED BY RATING (HIGHEST FIRST) ---");
					movies.stream().sorted(Comparator.comparing(Movie::getRating).reversed())
							.forEach(movie -> System.out.println(movie.getTitle() + " -> " + movie.getRating()));
					break;

				case 5:
					System.out.print("Enter release year baseline floor (e.g., 2020): ");
					int inputYear = scanner.nextInt();
					System.out.println("\n--- MOVIES RELEASED AFTER " + inputYear + " ---");
					movies.stream().filter(movie -> movie.getReleaseYear() > inputYear)
							.forEach(movie -> System.out.println(movie.getTitle()));
					break;

				case 6:
					System.out.println("\n--- AVERAGE MOVIE RATING ---");
					double average = movies.stream().mapToDouble(Movie::getRating).average().orElse(0);
					System.out.println("Average Rating: " + average);
					break;

				case 7:
					System.out.println("\n--- GENRE DISTRIBUTION ---");
					Map<String, Long> genreCount = movies.stream()
							.collect(Collectors.groupingBy(Movie::getGenre, Collectors.counting()));
					genreCount.forEach((genre, count) -> System.out.println(genre + " -> " + count));
					break;

				case 8:
					System.out.print("How many top-viewed items should be shown? (e.g., 5): ");
					int limitCount = scanner.nextInt();
					System.out.println("\n--- TOP " + limitCount + " MOST WATCHED MOVIES ---");
					movies.stream().sorted(Comparator.comparing(Movie::getViews).reversed()).limit(limitCount)
							.forEach(movie -> System.out.println(movie.getTitle() + " -> " + movie.getViews()));
					break;

				case 9:
					System.out.println("\n--- GENRE WISE AVERAGE RATING ---");
					Map<String, Double> genreAvg = movies.stream()
							.collect(Collectors.groupingBy(Movie::getGenre, Collectors.averagingDouble(Movie::getRating)));
					genreAvg.forEach((genre, avg) -> System.out.println(genre + " -> " + avg));
					break;

				case 10:
					System.out.print("Enter minimum duration (minutes): ");
					int minDur = scanner.nextInt();
					System.out.print("Enter maximum duration (minutes): ");
					int maxDur = scanner.nextInt();
					System.out.println("\n--- MOVIES BETWEEN " + minDur + " AND " + maxDur + " MINUTES ---");
					movies.stream().filter(movie -> movie.getDuration() >= minDur && movie.getDuration() <= maxDur)
							.forEach(movie -> System.out.println(movie.getTitle()));
					break;

				case 11:
					System.out.print("Enter minimum required views floor (e.g., 1000000): ");
					long viewFloor = scanner.nextLong();
					System.out.println("\n--- MOVIES WITH > " + viewFloor + " VIEWS ---");
					movies.stream().filter(movie -> movie.getViews() > viewFloor)
							.forEach(movie -> System.out.println(movie.getTitle()));
					break;

				case 12:
					System.out.println("\n--- LONGEST MOVIE IN EACH GENRE ---");
					Map<String, Optional<Movie>> longest = movies.stream().collect(
							Collectors.groupingBy(Movie::getGenre, Collectors.maxBy(Comparator.comparing(Movie::getDuration))));
					longest.forEach((genre, movie) -> 
							System.out.println(genre + " -> " + (movie.isPresent() ? movie.get().getTitle() : "N/A")));
					break;

				case 13:
					System.out.print("Enter progress completion percentage cut-off threshold (e.g., 90): ");
					double thresholdPercent = scanner.nextDouble();
					System.out.println("\n--- COMPLETION RATE ANALYSIS ---");
					long completedUsers = watchingList.stream().filter(w -> w.getCompletionPercentage() > thresholdPercent).count();
					double completionRate = (double) completedUsers / watchingList.size() * 100;
					System.out.println("Completion Rate (" + thresholdPercent + "%+ threshold): " + completionRate + "%");
					break;

				case 14:
					System.out.println("\n--- TRENDING MOVIES (Post-2022, Rating > 7.5, Views > 500k) ---");
					movies.stream()
							.filter(movie -> movie.getReleaseYear() >= 2022 && movie.getRating() > 7.5 && movie.getViews() > 500000)
							.forEach(movie -> System.out.println(movie.getTitle()));
					break;

				case 15:
					System.out.print("Enter user's favorite genre preference for discovery: ");
					String favoriteGenre = scanner.nextLine();
					System.out.println("\n--- RECOMMENDED UNWATCHED " + favoriteGenre.toUpperCase() + " MOVIES ---");
					Set<String> watchedMovieIds = watchingList.stream().map(UserWatching::getMovieId).collect(Collectors.toSet());
					movies.stream().filter(movie -> movie.getGenre().equalsIgnoreCase(favoriteGenre))
							.filter(movie -> !watchedMovieIds.contains(movie.getMovieId()))
							.sorted(Comparator.comparing(Movie::getRating).reversed()).limit(5)
							.forEach(movie -> System.out.println(movie.getTitle()));
					break;

				case 16:
					System.out.println("\n--- REVENUE OPTIMIZATION TARGETS (High Views + Low Ratings) ---");
					movies.stream().filter(movie -> movie.getViews() > 1_000_000 && movie.getRating() < 6)
							.forEach(movie -> System.out.println(movie.getTitle() + " -> " + movie.getRating()));
					break;

				case 17:
					System.out.println("\n--- BINGE WORTHY CONTENT GROUPS ---");
					Map<String, List<Movie>> genreMovies = movies.stream().collect(Collectors.groupingBy(Movie::getGenre));
					genreMovies.forEach((genre, movieList) -> {
						System.out.println("\nGenre: " + genre);
						movieList.forEach(movie -> System.out.println(" - " + movie.getTitle()));
					});
					break;

				case 18:
					System.out.println("\n--- FINAL METRIC REPORT ---");
					Map<String, List<Movie>> report = movies.stream().collect(Collectors.groupingBy(Movie::getGenre));
					report.forEach((genre, movieList) -> {
						long totalMoviesInGenre = movieList.size();
						double avgRating = movieList.stream().mapToDouble(Movie::getRating).average().orElse(0);
						long totalViews = movieList.stream().mapToLong(Movie::getViews).sum();
						Optional<Movie> topMovie = movieList.stream().max(Comparator.comparing(Movie::getRating));
						
						System.out.println("\nGenre: " + genre);
						System.out.println("Total Movies: " + totalMoviesInGenre);
						System.out.println("Average Rating: " + avgRating);
						System.out.println("Total Views: " + totalViews);
						System.out.println("Top Movie: " + (topMovie.isPresent() ? topMovie.get().getTitle() : "N/A"));
					});
					break;

				default:
					System.out.println("Invalid selection option! Select a numeric choice between 1 and 18.");
			}
		}
		scanner.close();
	}
}
