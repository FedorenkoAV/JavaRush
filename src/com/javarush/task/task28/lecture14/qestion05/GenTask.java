package com.javarush.task.task28.lecture14.qestion05;

import java.util.Random;

//Генератор задач
public class GenTask {
    /**
     * dont need delay when geting task
     */
    private static final int NO_NEED_TIMEOUT = 0;

    /**
     * need short when geting task
     */
    private static final int SMALL_TIMEOUT = 1;

    /**
     * need not long when geting task
     */
    private static final int MEDIUM_TIMEOUT = 2;

    /**
     * need long when geting task
     */
    private static final int HEIGHT_TIMEOUT = 3;


    /**
     * time of short delay in milesiconds
     */
    private static final int TIMEOUT_SMALL = 100;

    /**
     * time of not long delay in milesiconds
     */
    private static final int TIMEOUT_MEDIUM = 300;

    /**
     * time of long delay in milesiconds
     */
    private static final int TIMEOUT_HEIGHT = 1000;

    private Random random = new Random();

    /**
     * generate task
     * <p>
     * <p>
     * <p>
     * 50% - the dont hapen time delay
     * <p>
     * 16% - hapen short time delay
     * <p>
     * 16% - hapen not long time delay
     * <p>
     * 16% - hapen long time delay
     *
     * @return new task;
     */
    public Task next() {
        int needDelay = random.nextInt(2);
        if (needDelay > 0) {
            needDelay = random.nextInt(3) + 1;
            try {
                switch (needDelay) {
                    case SMALL_TIMEOUT:
                        Thread.sleep(TIMEOUT_SMALL);
                        break;
                    case MEDIUM_TIMEOUT:
                        Thread.sleep(TIMEOUT_MEDIUM);
                        break;
                    case HEIGHT_TIMEOUT:
                        Thread.sleep(TIMEOUT_HEIGHT);
                        break;
                    default:
                        System.err.println(getClass().getCanonicalName());
                        System.err.println(needDelay);
                        System.exit(1);
                }
            } catch (InterruptedException ex) {
            }

        }
        return new Product();
    }
}