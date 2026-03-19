package com.javarush.task.task27.task2712;

import com.javarush.task.task27.task2712.ad.StatisticAdvertisementManager;
import com.javarush.task.task27.task2712.statistic.StatisticManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public class DirectorTablet {

    //какую сумму заработали на рекламе, сгруппировать по дням
    public void printAdvertisementProfit() {
        StatisticManager statisticManager = StatisticManager.getInstance();
        TreeMap<Date, Long> totalAmountPerDay = new TreeMap<>(statisticManager.getTotalAmountPerDay());
        SimpleDateFormat formatter = new SimpleDateFormat("d-MMM-yyyy", Locale.ENGLISH);
        long sum = 0L;
        for (Date date : totalAmountPerDay.descendingKeySet()) {
            long amount = totalAmountPerDay.get(date);
            sum += amount;
            if (amount > 0L) {
                ConsoleHelper.writeMessage(String.format(Locale.ENGLISH, "%s - %.2f", formatter.format(date), amount / 100.0));
            }
        }
        ConsoleHelper.writeMessage(String.format(Locale.ENGLISH, "Total - %.2f", sum / 100.0));
    }

    //загрузка (рабочее время) повара, сгруппировать по дням
    public void printCookWorkloading() {
        StatisticManager statisticManager = StatisticManager.getInstance();
        TreeMap<Date, Map<String, Integer>> timePerCookPerDateMap = new TreeMap<>(statisticManager.getTotalTimePerCook());
        SimpleDateFormat formatter = new SimpleDateFormat("d-MMM-yyyy", Locale.ENGLISH);
        for (Date date : timePerCookPerDateMap.descendingKeySet()) {
            ConsoleHelper.writeMessage(formatter.format(date));
            TreeMap<String, Integer> timePerCookMap = new TreeMap<>(timePerCookPerDateMap.get(date));
            for (Map.Entry<String, Integer> entry : timePerCookMap.entrySet()) {
                ConsoleHelper.writeMessage(String.format(Locale.ENGLISH, "%s - %.0f min", entry.getKey(), entry.getValue() / 60.0));
            }
            ConsoleHelper.writeMessage("");
        }
    }

    //список активных роликов и оставшееся количество показов по каждому
    public void printActiveVideoSet() {
        StatisticAdvertisementManager.getInstance().getVideoList().stream()
                .filter(a -> a.getHits() > 0)
                .sorted((o1, o2) -> o1.getName().compareToIgnoreCase(o2.getName()))
                .forEach(a -> ConsoleHelper.writeMessage(String.format("%s - %d", a.getName(), a.getHits())));
    }

    //список неактивных роликов (с оставшемся количеством показов равным нулю)
    public void printArchivedVideoSet() {
        StatisticAdvertisementManager.getInstance().getVideoList().stream()
                .filter(a -> a.getHits() == 0)
                .sorted((o1, o2) -> o1.getName().compareToIgnoreCase(o2.getName()))
                .forEach(a -> ConsoleHelper.writeMessage(a.getName()));
    }
}





























