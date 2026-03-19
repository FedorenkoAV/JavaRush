package com.javarush.task.task27.task2712.ad;

import com.javarush.task.task27.task2712.ConsoleHelper;
import com.javarush.task.task27.task2712.statistic.StatisticManager;
import com.javarush.task.task27.task2712.statistic.event.VideoSelectedEventDataRow;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//Рекламный менеджер, подбирает оптимальный набор роликов и их последовательность для каждого заказа.
//Он также взаимодействует с плеером и отображает ролики.
public class AdvertisementManager {

    private final AdvertisementStorage storage = AdvertisementStorage.getInstance();
    private int timeSeconds;
    private List<Advertisement> optimalVideoSet;// - список видео-роликов, отобранных для показа
    private long amount;// - сумма денег в копейках
    private int totalDuration;// - общая продолжительность показа отобранных рекламных роликов

    public AdvertisementManager(int timeSeconds) {
        this.timeSeconds = timeSeconds;
    }

    //Подобрать список видео из доступных, просмотр которых обеспечивает максимальную выгоду
    //Если нет рекламных видео, которые можно показать посетителю, то бросить NoVideoAvailableException
    //Отобразить все рекламные ролики, отобранные для показа, в порядке уменьшения стоимости показа одного рекламного
    //ролика в копейках.
    //Вторичная сортировка - по увеличению стоимости показа одной секунды рекламного ролика в тысячных частях копейки.
    public void processVideos() throws NoVideoAvailableException {
        if (storage.list().isEmpty()) {
            throw new NoVideoAvailableException();
        }
        selectVideo(AdvertisementStorage.getInstance().list(), new ArrayList<>(), timeSeconds);
        optimalVideoSet.sort((o1, o2) -> {
            long amountPerOneDisplaying1 = o1.getAmountPerOneDisplaying();
            long amountPerOneDisplaying2 = o2.getAmountPerOneDisplaying();
            int compare1 = Long.compare(amountPerOneDisplaying2, amountPerOneDisplaying1);
            if (compare1 != 0) {
                return compare1;
            }
            long l1 = o1.getAmountPerOneDisplaying() * 1000 / o1.getDuration();
            long l2 = o2.getAmountPerOneDisplaying() * 1000 / o2.getDuration();
            return Long.compare(l1, l2);
        });
        StatisticManager.getInstance().register(new VideoSelectedEventDataRow(optimalVideoSet, amount, totalDuration));
        for (Advertisement advertisement : optimalVideoSet) {
            ConsoleHelper.writeMessage(String.format("%s is displaying... %d, %d", advertisement.getName(), advertisement.getAmountPerOneDisplaying(), advertisement.getAmountPerOneDisplaying() * 1000 / advertisement.getDuration()));
            advertisement.revalidate();
        }

    }

    /* List<Advertisement> advertisementList - Общий список рекламных роликов
     * List<Advertisement> collectList - список в который подбираются ролики из общего списка
     * int remainTime - время показа подобранных роликов
     */
    private void selectVideo(List<Advertisement> advertisementList, List<Advertisement> collectList, int remainTime) {
        if (advertisementList.isEmpty()) {//Если общий список рекламных роликов пуст,
            optimalVideoSetSelector(collectList);
            return;
        }
        List<Advertisement> filteredList = advertisementList.stream()//Создаем фильтрованный список из общего
                .filter(a -> a.getHits() > 0)//оставляем только ролики, с положительным числом показов
                .filter(a -> a.getDuration() <= remainTime)//отфильтровываем ролики, продолжительность которых больше, чем осталось времени
                .collect(Collectors.toList());
        if (filteredList.isEmpty()) {//Если после фильтрации список рекламных роликов пуст,
            optimalVideoSetSelector(collectList);
            return;
        }
        List<Advertisement> newAdvertisementList = new ArrayList<>(filteredList);//
        for (Advertisement advertisement : filteredList) {
            List<Advertisement> newCollectList = new ArrayList<>(collectList);
            newCollectList.add(advertisement);
            newAdvertisementList.remove(advertisement);
            selectVideo(newAdvertisementList, newCollectList, remainTime - advertisement.getDuration());
        }
    }

    private void optimalVideoSetSelector(List<Advertisement> collectList) {
        if (optimalVideoSet == null || optimalVideoSet.isEmpty()) {
            setNewOptimalVideoSet(collectList);
            return;
        }
        //1 Сравниваем суммы денег, которые будут получены от показов
        long moneySum2 = collectList.stream().mapToLong(Advertisement::getAmountPerOneDisplaying).sum();
        if (moneySum2 > amount) {
            setNewOptimalVideoSet(collectList);
            return;
        } else if (moneySum2 < amount) {
            return;
        }
        //2 Сравниваем чтобы суммарное время было максимальным
        int totalTime2 = collectList.stream().mapToInt(Advertisement::getDuration).sum();
        if (totalTime2 > totalDuration) {
            setNewOptimalVideoSet(collectList);
            return;
        } else if (totalTime2 < totalDuration) {
            return;
        }
        //3 Сравниваем чтобы было минимальное количество роликов
        long count1 = optimalVideoSet.size();
        long count2 = collectList.size();
        if (count1 > count2) {
            setNewOptimalVideoSet(collectList);
        }
    }

    private void setNewOptimalVideoSet(List<Advertisement> newOptimalVideoSet) {
        optimalVideoSet = newOptimalVideoSet;
        amount = optimalVideoSet.stream().mapToLong(Advertisement::getAmountPerOneDisplaying).sum();
        totalDuration = optimalVideoSet.stream().mapToInt(Advertisement::getDuration).sum();
    }
}





























