package com.javarush.task.task27.task2712.ad;

import java.util.List;

public class StatisticAdvertisementManager {

    private static StatisticAdvertisementManager instance;

    private AdvertisementStorage advertisementStorage = AdvertisementStorage.getInstance();

    private StatisticAdvertisementManager() {

    }

    public static StatisticAdvertisementManager getInstance() {
        if (instance == null) {
            instance = new StatisticAdvertisementManager();
        }
        return instance;
    }

    public List<Advertisement> getVideoList() {
        return advertisementStorage.list();
    }
}





























