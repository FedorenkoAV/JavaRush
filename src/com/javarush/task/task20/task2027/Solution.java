package com.javarush.task.task20.task2027;

import java.util.ArrayList;
import java.util.List;

/*
Кроссворд
*/

public class Solution {
    public static void main(String[] args) {
        int[][] crossword = new int[][]{
                {'f', 'd', 'e', 'r', 'l', 'k'},
                {'u', 's', 'a', 'm', 'e', 'o'},
                {'l', 'n', 'g', 'r', 'o', 'v'},
                {'m', 'l', 'p', 'r', 'r', 'h'},
                {'p', 'o', 'e', 'e', 'j', 'j'}
        };
        int[][] crossword2 = new int[][]{
                {'f', 't', 'a', 't', 'a', 't'},
                {'u', 's', 'a', 'm', 'e', 'o'},
                {'l', 'n', 'g', 'r', 'o', 'v'},
                {'m', 'l', 'p', 'r', 'r', 'h'},
                {'p', 'o', 'e', 'e', 'j', 'j'}
        };
        int[][] crossword3 = new int[][]{
                {'f', 'd', 'e', 'r', 'l', 'k', 'd', 'e', 'r', 'l', 'k'},
                {'u', 's', 'a', 'm', 'e', 'o', 's', 'a', 'm', 'e', 'o'},
                {'l', 'n', 'g', 'r', 'o', 'v', 'n', 'g', 'r', 'o', 'v'},
                {'m', 'l', 'p', 'r', 'r', 'h', 'l', 'p', 'r', 'r', 'h'},
                {'p', 'o', 'e', 'e', 'j', 'j', 'o', 'e', 'e', 'j', 'j'},
                {'l', 'n', 'g', 'r', 'o', 'v', 'n', 'g', 'r', 'o', 'v'},
                {'m', 'l', 'p', 'r', 'r', 'h', 'l', 'p', 'r', 'r', 'h'},
                {'p', 'o', 'e', 'e', 'j', 'j', 'o', 'e', 'e', 'j', 'j'}
        };
        int[][] crossword4 = new int[][]{
                {'f', 'd', 'e', 'r', 'l', 'k', 'd', 'e', 'r', 'l', 'k'},
                {'u', 's', 'a', 'm', 'e', 'o', 's', 'a', 'm', 'e', 'o'},
                {'l', 'n', 'g', 'r', 'o', 'v', 'n', 'g', 'r', 'o', 'v'},
                {'m', 'l', 'p', 'r', 'r', 'h', 'l', 'p', 'r', 'r', 'h'},
                {'p', 'o', 'e', 'e', 'j', 'j', 'o', 'e', 'e', 'j', 'j'},
                {'l', 'n', 'g', 'r', 'o', 'v', 'n', 'g', 'r', 'o', 'v'},
                {'m', 'l', 'p', 'r', 'r', 'h', 'l', 'p', 'r', 'r', 'h'},
                {'p', 'o', 'e', 'e', 'j', 'j', 'o', 'e', 'e', 'j', 'j'}
        };
        int[][] crossword5 = new int[][]{
                {'f', 'd', 'e', 'r', 'l', 'k'},
                {'u', 's', 'a', 'm', 'e', 'o'},
                {'l', 'n', 'g', 'r', 'o', 'v'},
                {'m', 'l', 'p', 'r', 'r', 'h'},
                {'p', 'o', 'e', 'e', 'j', 'j'},
                {'f', 'e', 'e', 'e', 'l', 'e'},
                {'u', 's', 'n', 'n', 'n', 'o'},
                {'l', 'e', 'n', 'o', 'n', 'e'},
                {'m', 'm', 'n', 'n', 'n', 'h'},
                {'p', 'e', 'e', 'e', 'j', 'e'}
        };
        int[][] crossword6 = new int[][]{
                {'x', 'y'},
                {'x', 'y'},
                {'x', 'y'},
                {'x', 'y'}
        };
        int[][] crossword7 = new int[][]{
                {' ', 'd', 'l', 'r', 'o', 'w'},
                {' ', 'r', ' ', ' ', 'r', ' '},
                {' ', 'o', 'd', ' ', 'd', 'd'},
                {'d', 'w', 'o', 'r', 'd', 'r'},
                {'r', 'o', ' ', ' ', 'o', 'o'},
                {'o', 'r', ' ', ' ', ' ', 'w'},
                {'w', 'd', 'r', 'o', 'o', 'w'}
        };
        int[][] crossword8 = new int[][] {
                {'a', 'a', 'a'},
                {'a', 'o', 'a'},
                {'a', 'a', 'a'}
        };
        int[][] crossword9 = new int[][] {
                {'r', 'm', 'a', 'r', 'r', 'e'},
                {'m', 'e', 'a', 'e', 'e', 'm'},
                {'s', 'a', 'm', 'e', 's', 'o'},
                {'m', 'o', 'p', 'o', 'o', 'h'},
                {'h', 'r', 'e', 'm', 'h', 'h'}
        };
        int[][] crossword10 = new int[][] {
                {'a', 'a'},
                {'a', 'a'}
        };
        int[][] crossword11 = new int[][] {
                {'a', 'a', 'a'},
                {'a', 'o', 'a'},
                {'a', 'a', 'a'}
        };
//        List<Word> wordList = detectAllWords(crossword, "home", "same");
//        List<Word> wordList = detectAllWords(crossword, "home", "same", null, "mna", "erp", "", "uape", "r", "rr");
//        List<Word> wordList2 = detectAllWords(crossword4, "one");
//        List<Word> wordList3 = detectAllWords(crossword4, "one");
//        List<Word> wordList4 = detectAllWords(crossword4, "pmlpml");
//        List<Word> wordList5 = detectAllWords(crossword5, "home", "same", "emas", "ll", "l", "rr", "sf", "one", "nn",  "j");
//        List<Word> wordList6 = detectAllWords(crossword6, "xxxx", "yyyy");
//        List<Word> wordList7 = detectAllWords(crossword7, "world", "word");
//        List<Word> wordList8 = detectAllWords(crossword8, "aaa");
//        List<Word> wordList9 = detectAllWords(crossword9, "home", "same", "homer");
//        List<Word> wordList10 = detectAllWords(crossword10, "a");
        detectAllWords(crossword11, "aaa").forEach(System.out::println);
        /*
Ожидаемый результат
home - (5, 3) - (2, 0)
same - (1, 1) - (4, 1)

1. Ищем первую букву в массиве
2. Если нашли, то ищем вторую букву вокруг первой
3. Если нашли, то по найденному направлению собираем слово и сравниваем с заданным
         */
//        System.out.println("Ожидаемый результат");
//        System.out.println("home - (5, 3) - (2, 0)");
//        System.out.println("same - (1, 1) - (4, 1)");
//        System.out.println("Результат");
//        System.out.println();
//        System.out.println("wordList");
//        for (Word word : wordList) {
//            System.out.println(word.toString());
//        }
//        System.out.println();
//        System.out.println("wordList2");
//        for (Word word : wordList2) {
//            System.out.println(word.toString());
//        }
//        System.out.println();
//        System.out.println("wordList3");
//        for (Word word : wordList3) {
//            System.out.println(word.toString());
//        }
//        System.out.println();
//        System.out.println("wordList4");
//        for (Word word : wordList4) {
//            System.out.println(word.toString());
//        }
//        System.out.println();
//        System.out.println("wordList5");
//        for (Word word : wordList5) {
//            System.out.println(word.toString());
//        }
//        System.out.println();
//        System.out.println("wordList6");
//        for (Word word : wordList6) {
//            System.out.println(word.toString());
//        }
//        System.out.println();
//        System.out.println("wordList7");
//        for (Word word : wordList7) {
//            System.out.println(word.toString());
//        }
//        System.out.println();
//        System.out.println("wordList8");
//        for (Word word : wordList8) {
//            System.out.println(word.toString());
//        }
//        System.out.println();
//        System.out.println("wordList9");
//        for (Word word : wordList9) {
//            System.out.println(word.toString());
//        }
//        cord
    }

    public static List<Word> detectAllWords(int[][] crossword, String... words) {
        List<Word> wordList = new ArrayList<>();
        for (String word : words) {
            if (word == null || word.equals("")) {
                continue;
            }
            List<int[]> coordinates = findFirstChar(crossword, word.charAt(0));
            for (int[] cord : coordinates) {
                if (word.length() == 1) {
                    Word letter = new Word(word);
                    letter.setStartPoint(cord[1], cord[0]);
                    letter.setEndPoint(cord[1], cord[0]);
                    wordList.add(letter);
                    continue;
                }
                List<int[]> directions = findDirection(cord, crossword, word.charAt(1));
                for (int[] direction : directions) {
                    String newWord = buildWord(cord, direction, crossword, word.length());
                    if (newWord.equals(word)) {
                        Word findedWord = new Word(word);
                        findedWord.setStartPoint(cord[1], cord[0]);
                        findedWord.setEndPoint((word.length() - 1) * direction[1] + cord[1], (word.length() - 1) * direction[0] + cord[0]);
                        wordList.add(findedWord);
                    }
                }
            }
        }
        return wordList;
    }

    private static String buildWord(int[] coord, int[] direction, int[][] crossword, int length) {
        StringBuilder word = new StringBuilder();
        int x = coord[1];
        int y = coord[0];
        int dx = direction[1];
        int dy = direction[0];
        for (int i = 0; i < length; i++) {
            word.append((char) crossword[y][x]);
            x += dx;
            y += dy;
            if (x >= crossword[0].length || x < 0 || y >= crossword.length || y < 0) {
                break;
            }
        }
        return word.toString();
    }

    private static List<int[]> findDirection(int[] coord, int[][] crossword, char aChar) {
        List<int[]> directions = new ArrayList<>();
        int i = coord[0];
        int j = coord[1];
        for (int l = -1; l < 2; l++) {
            int y = i + l;
            for (int k = -1; k < 2; k++) {
                int x = j + k;
                if (l == 0 && k == 0 || x >= crossword[0].length || x < 0 || y >= crossword.length || y < 0) {
                    continue;
                }
                if (crossword[y][x] == aChar) {
                    directions.add(new int[]{l, k});
                }
            }
        }
        return directions;
    }

    private static List<int[]> findFirstChar(int[][] crossword, char aChar) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < crossword.length; i++) {
            for (int j = 0; j < crossword[i].length; j++) {
                if (aChar == crossword[i][j]) {
                    coordinates.add(new int[]{i, j});
                }
            }
        }
        return coordinates;
    }

    public static class Word {
        private String text;
        private int startX;
        private int startY;
        private int endX;
        private int endY;

        public Word(String text) {
            this.text = text;
        }

        public void setStartPoint(int i, int j) {
            startX = i;
            startY = j;
        }

        public void setEndPoint(int i, int j) {
            endX = i;
            endY = j;
        }

        @Override
        public String toString() {
            return String.format("%s - (%d, %d) - (%d, %d)", text, startX, startY, endX, endY);
        }
    }
}






























