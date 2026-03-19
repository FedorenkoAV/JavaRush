package com.javarush.task.task27.task2712.statistic.event;

import com.javarush.task.task27.task2712.ad.Advertisement;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class VideoSelectedEventDataRow implements EventDataRow {

    private Date currentDate;
    private List<Advertisement> optimalVideoSet;// - список видео-роликов, отобранных для показа
    private long amount;// - сумма денег в копейках
    private int totalDuration;// - общая продолжительность показа отобранных рекламных роликов

    public VideoSelectedEventDataRow(List<Advertisement> optimalVideoSet, long amount, int totalDuration) {
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(new Date());
//        Random random = new Random();
//        calendar.set(Calendar.DATE, random.nextInt(27) + 1);
//        currentDate = calendar.getTime();
        currentDate = new Date();
        this.optimalVideoSet = optimalVideoSet;
        this.amount = amount;
        this.totalDuration = totalDuration;
    }

    @Override
    public EventType getType() {
        return EventType.SELECTED_VIDEOS;
    }

    @Override
    public Date getDate() {
        return currentDate;
    }

    @Override
    public int getTime() {
        return totalDuration;
    }

    public long getAmount() {
        return amount;
    }
}





























