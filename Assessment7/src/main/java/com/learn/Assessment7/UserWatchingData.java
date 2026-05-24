package com.learn.Assessment7;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
 
public class UserWatchingData {
 
    public static List<UserWatching> getWatchingData() {
        List<UserWatching> watchingList = new ArrayList<>();
 
        watchingList.add(new UserWatching("U1", "M101", 150, 98, 9.9, LocalDate.of(2025, 1, 10)));
        watchingList.add(new UserWatching("U2", "M102", 160, 100, 9.8, LocalDate.of(2025, 2, 15)));
        watchingList.add(new UserWatching("U3", "M103", 120, 95, 8.8, LocalDate.of(2025, 3, 20)));
        watchingList.add(new UserWatching("U4", "M104", 100, 60, 7.6, LocalDate.of(2025, 4, 12)));
        watchingList.add(new UserWatching("U5", "M105", 142, 100, 10.0, LocalDate.of(2025, 2, 1)));
        watchingList.add(new UserWatching("U6", "M112", 40, 35, 5.9, LocalDate.of(2025, 5, 1)));
 
        return watchingList;
    }
}
 
