package com.javarush.task.task30.task3012;

/*
Получи заданное число
*/

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        solution.createExpression(74);
        solution.createExpression(1234);
        solution.createExpression(2);
    }

    public void createExpression(int number) {
        //напишите тут ваш код
        int a = number;
        List<Integer> integers = new ArrayList<>();
        int q;
        int r;
        while (a > 0) {
            q = a / 3;
            r = a % 3;
            if (r == 2) {
                integers.add(-1);
                q = q + 1;
            } else {
                integers.add(r);
            }
            a = q;
        }

        StringBuilder result = new StringBuilder();
        result.append(number).append(" =");
        int[] arr = {1, 3, 9, 27, 81, 243, 729, 2187};
        for (int i = 0; i < integers.size(); i++) {
            int integer = integers.get(i);
            if(integer == 0) {
                continue;
            }
            if (integer == 1) {
                result.append(" + ");
            }
            if (integer == -1) {
                result.append(" - ");
            }
            result.append(arr[i]);
        }
        System.out.println(result);
    }
}





























