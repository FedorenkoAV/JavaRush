package com.javarush.task.task20.task2026;

/*
Алгоритмы-прямоугольники
*/

public class Solution {
    public static void main(String[] args) {
        byte[][] a1 = new byte[][]{
                {1, 1, 0, 0},
                {1, 1, 0, 0},
                {1, 1, 0, 0},
                {1, 1, 0, 1}
        };
        byte[][] a2 = new byte[][]{
                {1, 0, 0, 1},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {1, 0, 0, 1}
        };
        byte[][] a3 = new byte[][]{
                {1, 1, 0, 0, 0, 0},
                {1, 1, 0, 1, 1, 0},
                {1, 1, 0, 0, 0, 0},
                {1, 1, 0, 1, 0, 0},
                {0, 0, 0, 1, 0, 0},
                {1, 1, 0, 1, 0, 1}
        };
        byte[][] a4 = new byte[][]{
                {1, 1, 1, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1}
        };
        byte[][] a5 = new byte[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        byte[][] a6 = new byte[][]{
                {0, 0, 0, 0},
                {0, 1, 1, 0},
                {0, 1, 1, 0},
                {0, 0, 0, 0}
        };
        byte[][] a7 = new byte[][]{
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1}
        };
        byte[][] a8 = new byte[][]{
                {1, 0, 1, 1, 0, 1, 0, 1, 0, 0, 0, 0, },
                {1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, },
                {1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, },
                {0, 0, 1, 1, 0, 1, 1, 1, 1, 0, 1, 1, },
                {0, 0, 1, 1, 0, 1, 1, 1, 1, 0, 1, 1, },
                {0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, },
                {1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, }
        };

        int count1 = getRectangleCount(a1);
        System.out.println("count = " + count1 + ". Должно быть 2");
        int count2 = getRectangleCount(a2);
        System.out.println("count = " + count2 + ". Должно быть 4");
        int count3 = getRectangleCount(a3);
        System.out.println("count = " + count3 + ". Должно быть 5");
        int count4 = getRectangleCount(a4);
        System.out.println("count = " + count4 + ". Должно быть 1");
        int count5 = getRectangleCount(a5);
        System.out.println("count = " + count5 + ". Должно быть 0");
        int count6 = getRectangleCount(a6);
        System.out.println("count = " + count6 + ". Должно быть 1");
        int count7 = getRectangleCount(a7);
        System.out.println("count = " + count7 + ". Должно быть 4");
        int count8 = getRectangleCount(a8);
        System.out.println("count = " + count8 + ". Должно быть 10");
    }

    public static int getRectangleCount(byte[][] a) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] == 1) {
                    count++;
                    repaintRectangle(a, i, j);
                }
            }
        }
        return count;
    }

    private static void repaintRectangle(byte[][] a, int i, int j) {
        int k = j;
        while (a[i][j] != 0) {
            while (a[i][j] != 0) {
                a[i][j] = 2;
                j++;
                if(j == a[i].length) {
                    break;
                }
            }
            i++;
            if(i == a.length) {
                break;
            }
            j = k;
        }
    }
}






























