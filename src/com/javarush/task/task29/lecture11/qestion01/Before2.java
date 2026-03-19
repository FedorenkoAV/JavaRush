package com.javarush.task.task29.lecture11.qestion01;

public class Before2 {
    public void logMessage(String prefix, String name, int logLevel, Throwable exception) {
        String title;
        if (prefix != null) {
            title = prefix + ": " + name;
        } else {
            title = name;
        }
        doLog(logLevel, title, exception.getMessage(), exception.getCause(), exception
                .getStackTrace());
    }

    private void doLog(int level, String title, String message, Throwable cause, StackTraceElement[] stackTraceElement) {
        //Do logging
    }
}
