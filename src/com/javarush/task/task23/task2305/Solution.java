package com.javarush.task.task23.task2305;

/*
Inner
*/

public class Solution {
    public InnerClass[] innerClasses = new InnerClass[2];

    public class InnerClass {
    }

    public static Solution[] getTwoSolutions() {
        Solution s0 = new Solution();
        InnerClass ic0 = s0.new InnerClass();
        InnerClass ic1 = s0.new InnerClass();
        s0.innerClasses[0] = ic0;
        s0.innerClasses[1] = ic1;

        Solution s1 = new Solution();
        InnerClass ic2 = s1.new InnerClass();
        InnerClass ic3 = s1.new InnerClass();
        s1.innerClasses[0] = ic2;
        s1.innerClasses[1] = ic3;

        Solution[] solutions = new Solution[2];
        solutions[0] = s0;
        solutions[1] = s1;
        return solutions;
    }

    public static void main(String[] args) {

    }
}






























