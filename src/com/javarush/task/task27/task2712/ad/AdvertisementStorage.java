package com.javarush.task.task27.task2712.ad;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

//хранилище рекламных роликов
public class AdvertisementStorage {

    private static AdvertisementStorage instance;

    private final List<Advertisement> videos = new ArrayList<>();

    private AdvertisementStorage() {
        Object someContent = new Object();
        videos.add(new Advertisement(someContent, "First Video", 5000, 100, 3 * 60)); // 3 min
        videos.add(new Advertisement(someContent, "second Video", 100, 10, 15 * 60)); //15 min
        videos.add(new Advertisement(someContent, "a Third Video", 400, 2, 10 * 60)); //10 min
        videos.add(new Advertisement(someContent, "четвертое видео", 400, 4, 10 * 60)); //10 min
        videos.add(new Advertisement(someContent, "первое видео", 400, 4, 10 * 60)); //10 min
        videos.add(new Advertisement(someContent, "First dead видео", 400, 0, 10 * 60)); //10 min
        videos.add(new Advertisement(someContent, "второе dead видео", 400, 0, 10 * 60)); //10 min
//        videos.add(new Advertisement(someContent, "1 Video", 400, 2, 1)); //10 min
//        videos.add(new Advertisement(someContent, "2 Video", 400, 2, 2)); //10 min
//        videos.add(new Advertisement(someContent, "3 Video", 400, 2, 3)); //10 min
//        videos.add(new Advertisement(someContent, "4 Video", 400, 2, 4)); //10 min
//        videos.add(new Advertisement(someContent, "5 Video", 400, 2, 5)); //10 min
//        videos.add(new Advertisement(someContent, "6 Video", 400, 2, 6)); //10 min
//        videos.add(new Advertisement(someContent, "7 Video", 400, 2, 7)); //10 min
//        videos.add(new Advertisement(someContent, "8 Video", 400, 2, 8)); //10 min
//        videos.add(new Advertisement(someContent, "9 Video", 400, 2, 9)); //10 min
//        videos.add(new Advertisement(someContent, "10 Video", 400, 2, 10)); //10 min

//        videos.add(new Advertisement(someContent, "Video 001", 500, 10, 5 * 60));   // 5 min
//        videos.add(new Advertisement(someContent, "Video 002", 700, 10, 7 * 60));   // 7 min
//        videos.add(new Advertisement(someContent, "Video 003", 500, 10, 5 * 60));   // 5 min
//        videos.add(new Advertisement(someContent, "четвертое видео", 1500, 10, 15 * 60)); // 15 min
//        videos.add(new Advertisement(someContent, "Video 005", 700, 10, 7 * 60));   // 7 min
//        videos.add(new Advertisement(someContent, "Video 006", 100, 10, 1 * 60));   // 1 min

//        Object videoContent = new Object();
//        Advertisement[] ads = {
//                new Advertisement(videoContent, "Video 01",
//                        5000, 100, 3 * 60),
//                new Advertisement(videoContent, "Video 02",
//                        100, 10, 15 * 60),
//                new Advertisement(videoContent, "Video 03",
//                        400, 2, 10 * 60),
//                new Advertisement(videoContent, "Video 04",
//                        5000, 100, 60 * 87),
//                new Advertisement(videoContent, "Video 05",
//                        500, 100, 60 * 12),
//                new Advertisement(videoContent, "Video 06",
//                        250, 50, 60 * 2),
//                new Advertisement(videoContent, "Video 07",
//                        250, 50, 60 * 3),
//                new Advertisement(videoContent, "Video 08",
//                        250, 50, 60 * 5),
//                new Advertisement(videoContent, "Video 09",
//                        250, 50, 60 * 2),
//                new Advertisement(videoContent, "Video 10",
//                        250, 50, 60 * 10),
//        };
//        videos.addAll(Arrays.asList(ads));
    }

    public static AdvertisementStorage getInstance() {
        if (instance == null) {
            instance = new AdvertisementStorage();
        }
        return instance;
    }

    public List<Advertisement> list() {
//        return Collections.unmodifiableList(videos);
        return videos;
    }

    public void add(Advertisement advertisement) {
        videos.add(advertisement);
    }
}





























