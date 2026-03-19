package com.javarush.task.task26.task2605;

//import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;

import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/*
Трудолюбие - душа всякого дела и залог благосостояния
*/

public class Solution {
    private static ScheduledExecutorService interruptScheduledExecutor;
    private static Thread taskThread;
    private static RethrowableTask task;

    public static void main(String[] args) throws Exception {
        runTaskBySchedule(new Runnable() {
                              @Override
                              public void run() {
                                  System.out.println("A");
                                  System.out.println(System.currentTimeMillis() / 1000 + " Запущена 1-я задача");
                                  throw new RuntimeException("it's test");
//                                  try {
//                                      Thread.sleep(10000);
//                                  } catch (InterruptedException e) {
//                                      e.printStackTrace();
//                                  }
                              }
                          }, 1_0000, TimeUnit.MILLISECONDS
        );

        interruptScheduledExecutor.shutdown();
    }

    public static void runTaskBySchedule(final Runnable runnable, long timeout, TimeUnit unit) throws Exception {
        task = new RethrowableTask(runnable);
        taskThread = new Thread(task);
        taskThread.start();

        interruptScheduledExecutor = Executors.newScheduledThreadPool(1);
        interruptScheduledExecutor.schedule(new Runnable() {
            public void run() {
                System.out.println(System.currentTimeMillis() / 1000 + " Запущена 2-я задача");
                taskThread.interrupt();
            }
        }, timeout, unit);
        Thread.sleep(unit.toMillis(timeout));
        try {
            task.rethrow();
        } catch (Throwable throwable) {
            System.out.println(throwable.getMessage());
        }
    }

    /* Класс RethrowableTask имплементирует интерфейс Runnable
     * На вход принимает любой объект, реализующий интерфейс Runnable
     * и оборачивает его в try/catch
     * Если во время выполнения Runnable произойдет исключение, оно будет перехвачено
     * и занесено в переменную throwable, которая будет передана при запуске метода rethrow()
     */
    public static class RethrowableTask implements Runnable {
        private volatile Throwable throwable;
        private Runnable runnable;

        public RethrowableTask(Runnable runnable) {
            this.runnable = runnable;
        }

        public void run() {
            try {
                runnable.run();
            } catch (Throwable throwable) {
                System.out.println(System.currentTimeMillis() / 1000 + " Перехватил исключение");

                this.throwable = throwable;
            }
        }

        public void rethrow() throws Exception {
            System.out.println(System.currentTimeMillis() / 1000 + " Запрос исключения");
            if (throwable != null) {
                System.out.println("B");
                throw new Exception(throwable);
            }
        }
    }
}






























