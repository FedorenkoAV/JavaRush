package com.javarush.task.task30.task3008.client;

import com.javarush.task.task30.task3008.ConsoleHelper;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class BotClient extends Client {

    public class BotSocketThread extends SocketThread {

        @Override
        protected void clientMainLoop() throws IOException, ClassNotFoundException {
            sendTextMessage("Привет чатику. Я бот. Понимаю команды: дата, день, месяц, год, время, час, минуты, секунды.");
            super.clientMainLoop();
        }

        @Override
        protected void processIncomingMessage(String message) {
            ConsoleHelper.writeMessage(message);
            String[] strings = message.split(": ", 2);
            if (strings.length != 2) {
                return;
            }
            String userName = strings[0];
            String userData = strings[1].toLowerCase();
            Calendar calendar = new GregorianCalendar();
            Date date = calendar.getTime();
            SimpleDateFormat formatter;
            switch (userData) {
                case "дата":
                    formatter = new SimpleDateFormat("d.MM.YYYY");
                    break;
                case "день":
                    formatter = new SimpleDateFormat("d");
                    break;
                case "месяц":
                    calendar.get(Calendar.MONTH);
                    formatter = new SimpleDateFormat("MMMM");
                    break;
                case "год":
                    formatter = new SimpleDateFormat("YYYY");
                    break;
                case "время":
                    formatter = new SimpleDateFormat("H:mm:ss");
                    break;
                case "час":
                    formatter = new SimpleDateFormat("H");
                    break;
                case "минуты":
                    formatter = new SimpleDateFormat("m");
                    break;
                case "секунды":
                    formatter = new SimpleDateFormat("s");
                    break;
                default:
                    return;
            }
            String dateFormat = formatter.format(date);
            BotClient.this.sendTextMessage(String.format("Информация для %s: %s", userName, dateFormat));
        }

    }

    @Override
    protected SocketThread getSocketThread() {
        return new BotSocketThread();
    }

    @Override
    protected boolean shouldSendTextFromConsole() {
        return false;
    }

    @Override
    protected String getUserName() {
        return "date_bot_" + (int) (Math.random() * 100);
    }

    public static void main(String[] args) {
        new BotClient().run();
    }
}
























