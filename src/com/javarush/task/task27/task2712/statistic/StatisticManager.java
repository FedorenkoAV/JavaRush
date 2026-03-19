package com.javarush.task.task27.task2712.statistic;

import com.javarush.task.task27.task2712.statistic.event.CookedOrderEventDataRow;
import com.javarush.task.task27.task2712.statistic.event.EventDataRow;
import com.javarush.task.task27.task2712.statistic.event.EventType;
import com.javarush.task.task27.task2712.statistic.event.VideoSelectedEventDataRow;

import java.util.*;

public class StatisticManager {

    private static StatisticManager instance;

    private StatisticStorage statisticStorage = new StatisticStorage();

    private StatisticManager() {

    }

    public static StatisticManager getInstance() {
        if (instance == null) {
            instance = new StatisticManager();
        }
        return instance;
    }

    public void register(EventDataRow data) {
        statisticStorage.put(data);
    }

    private Date rejectTime(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    //достаёт из хранилища все данные, относящиеся к отображению рекламы, и считает общую прибыль за каждый день
    public Map<Date, Long> getTotalAmountPerDay() {
        List<EventDataRow> eventDataRows = statisticStorage.get(EventType.SELECTED_VIDEOS);
        Map<Date, Long> amountPerDayMap = new HashMap<>();
        for (EventDataRow eventDataRow : eventDataRows) {
            Date date = rejectTime(eventDataRow.getDate());
            VideoSelectedEventDataRow videoSelectedEventDataRow = (VideoSelectedEventDataRow) eventDataRow;
            long amount = videoSelectedEventDataRow.getAmount();
            if (amountPerDayMap.containsKey(date)) {
                amount += amountPerDayMap.get(date);
            }
            amountPerDayMap.put(date, amount);
        }
        return amountPerDayMap;
    }

    //достаёт из хранилища все данные, относящиеся к работе повара, и считает общую продолжительность работы для
    // каждого повара отдельно
    public Map<Date, Map<String, Integer>> getTotalTimePerCook() {
        List<EventDataRow> eventDataRows = statisticStorage.get(EventType.COOKED_ORDER);
        Map<Date, Map<String, Integer>> timePerCookPerDateMap = new HashMap<>();
        for (EventDataRow eventDataRow : eventDataRows) {
            CookedOrderEventDataRow cookedOrderEventDataRow = (CookedOrderEventDataRow) eventDataRow;
            Date date = rejectTime(cookedOrderEventDataRow.getDate());
            String cookName = cookedOrderEventDataRow.getCookName();
            int time = cookedOrderEventDataRow.getTime();
            Map<String, Integer> timePerCookMap;
            if (timePerCookPerDateMap.containsKey(date)) {
                timePerCookMap = timePerCookPerDateMap.get(date);
            } else {
                timePerCookMap = new HashMap<>();
            }
            if (timePerCookMap.containsKey(cookName)) {
                time += timePerCookMap.get(cookName);
            }
            timePerCookMap.put(cookName, time);
            timePerCookPerDateMap.put(date, timePerCookMap);
        }
        return timePerCookPerDateMap;
    }

    private class StatisticStorage {

        private Map<EventType, List<EventDataRow>> storage;

        public StatisticStorage() {
            storage = new HashMap<>();
            for (EventType eventType : EventType.values()) {
                storage.put(eventType, new ArrayList<>());
            }
        }

        private void put(EventDataRow data) {
            EventType key = data.getType();
            List<EventDataRow> value = storage.get(key);
            value.add(data);
        }

        private List<EventDataRow> get(EventType key) {
            return storage.get(key);
        }
    }
}





























