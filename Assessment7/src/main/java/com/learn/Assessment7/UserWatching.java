package com.learn.Assessment7;

import java.time.LocalDate;

public class UserWatching {
	private String useId;
	private String movieId;
	private int watchedMinutes;
	private double completionPercentage;
	private double userRating;
	private LocalDate watchedDate;
	public UserWatching(String useId, String movieId, int watchedMinutes, double completionPercentage,
			double userRating, LocalDate watchedDate) {
		super();
		this.useId = useId;
		this.movieId = movieId;
		this.watchedMinutes = watchedMinutes;
		this.completionPercentage = completionPercentage;
		this.userRating = userRating;
		this.watchedDate = watchedDate;
	}
	public String getUseId() {
		return useId;
	}
	public void setUseId(String useId) {
		this.useId = useId;
	}
	public String getMovieId() {
		return movieId;
	}
	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}
	public int getWatchedMinutes() {
		return watchedMinutes;
	}
	public void setWatchedMinutes(int watchedMinutes) {
		this.watchedMinutes = watchedMinutes;
	}
	public double getCompletionPercentage() {
		return completionPercentage;
	}
	public void setCompletionPercentage(double completionPercentage) {
		this.completionPercentage = completionPercentage;
	}
	public double getUserRating() {
		return userRating;
	}
	public void setUserRating(double userRating) {
		this.userRating = userRating;
	}
	public LocalDate getWatchedDate() {
		return watchedDate;
	}
	public void setWatchedDate(LocalDate watchedDate) {
		this.watchedDate = watchedDate;
	}
	

}
