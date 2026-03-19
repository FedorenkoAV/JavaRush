package com.javarush.task.task34.task3404;


import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* 
Рекурсия для мат. выражения
*/

public class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();

//// Level 0
//        System.out.println("Level 0");
        solution.recurse("sin(2*(-5+1.5*4)+28)", 0); // Expected output: 0.5 6
//        System.out.println("0.5 6 - expected output");
        solution.recurse("tan(2025 ^ 0.5)", 0); // Expected output: 1 2
//        System.out.println("1 2 - expected output");
//        System.out.println();
//// Level 1. Без операций
//        System.out.println("Level 1. Без операций");
//        solution.recurse("0", 0);
//        System.out.println("0 0 - expected output");
//        solution.recurse("0.0049", 0);
//        System.out.println("0 0 - expected output");
//        solution.recurse("0.305", 0);
//        System.out.println("0.3 0 - expected output");
//        solution.recurse("0.005", 0);
//        System.out.println("0.01 0 - expected output");
//        solution.recurse("0.3051", 0);
//        System.out.println("0.31 0 - expected output");
//        System.out.println();
//
////Level 2. Одна операция
//        System.out.println("Level 2. Одна операция");
//        solution.recurse("(0)", 0);
//        System.out.println("0 0 - expected output");
//        solution.recurse("tan(45)", 0);
//        System.out.println("1 1 - expected output");
//        solution.recurse("0+0.304", 0);
//        System.out.println("0.3 1 - expected output");
//        solution.recurse("(0.3051)", 0);
//        System.out.println("0.31 0 - expected output");
//        solution.recurse("0.000025+0.000012", 0);
//        System.out.println("0 1 - expected output");
//        System.out.println();
//
////Level 3. Две операций
//        System.out.println("Level 3. Две операций");
//        solution.recurse("-(0)", 0);
//        System.out.println("-0 1 - expected output");
//        solution.recurse("1 + 1+1", 0);
//        System.out.println("3 2 - expected output");
//        solution.recurse("0/(-3)", 0);
//        System.out.println("-0 2 - expected output");
//        solution.recurse("tan(-45)", 0);
//        System.out.println("-1 2 - expected output");
//        solution.recurse("sin(-30)", 0);
//        System.out.println("-0.5 2 - expected output");
//        solution.recurse("cos(-30)", 0);
//        System.out.println("0.87 2 - expected output");
//        solution.recurse("tan(-30)", 0);
//        System.out.println("-0.58 2 - expected output");
//        solution.recurse("sin(45) - cos(45)", 0);
//        System.out.println("0 3 - expected output");
//        solution.recurse("sin(100)-sin(100)", 0);
//        System.out.println("0 3 - expected output");
//        System.out.println();
////
////        Level 4. Много операций
//        System.out.println("Level 4. Много операций");
//        solution.recurse("-1*-1.0^2", 0);
//        System.out.println("-1 4 - expected output");
//        solution.recurse("-1*-1.00^2", 0);
//        System.out.println("-1 4 - expected output");
//        solution.recurse("(-2)*(-2)", 0);
//        System.out.println("4 3 - expected output");
//        solution.recurse("(-2)/(-2)", 0);
//        System.out.println("1 3 - expected output");
//        solution.recurse("-2^(-2)", 0);
//        System.out.println("0.25 3 - expected output");
//        solution.recurse("-1*(-1.00)^2", 0);
//        System.out.println("-1 4 - expected output");
//        solution.recurse("(-1 + (-2))", 0);
//        System.out.println("-3 3 - expected output");
//        solution.recurse("10-2^(2-1+1)", 0);
//        System.out.println("6 4 - expected output");
//        solution.recurse("-(-22+22*2)", 0);
//        System.out.println("-22 4 - expected output");
//        solution.recurse("2^10+2^(5+5)", 0);
//        System.out.println("2048 4 - expected output");
//        solution.recurse("cos(3 + 19*3)", 0);
//        System.out.println("0.5 3 - expected output");
//        System.out.println();
//
////        Level 5. Сложные операций
//        System.out.println("Level 5. Сложные операций");
//        solution.recurse("2+8*(9/4-1.5)^(1+1)", 0);
//        System.out.println("6.5 6 - expected output");
//        solution.recurse("-2+(-2+(-2)-2*(2+2))", 0);
//        System.out.println("-14 8 - expected output");
//        solution.recurse("-sin(2*(-5+1.5*4)+28)", 0);
//        System.out.println("-0.5 7 - expected output");
//        solution.recurse("sin(80+(2+(1+1))*(1+1)+2)", 0);
//        System.out.println("1 7 - expected output");
//        solution.recurse("1+(1+(1+1)*(1+1))*(1+1)+1", 0);
//        System.out.println("12 8 - expected output");
//        solution.recurse("tan(44+sin(89-cos(180)^2))", 0);
//        System.out.println("1 6 - expected output");
//        solution.recurse("1+4/2/2+2^2+2*2-2^(2-1+1)", 0);
//        System.out.println("6 11 - expected output");
//        solution.recurse("-(-2^(-2))+2+(-(-2^(-2)))", 0);
//        System.out.println("1.5 10 - expected output");
//        solution.recurse("-2-(-2-1-(-2)-(-2)-(-2-2-(-2)-2)-2-2)", 0);
//        System.out.println("-3 16 - expected output");
//        solution.recurse("1.01+(2.02-1+1/0.5*1.02)/0.1+0.25+41.1", 0);
//        System.out.println("72.96 8 - expected output");
//        solution.recurse("2*(589+((2454*0.1548/0.01*(-2+9^2))+((25*123.12+45877*25)+25))-547)", 0);
//        System.out.println("8302231.36 14 - expected output");
//        solution.recurse("sin(cos(60)*60)*cos(45) * tan(56.25) / ((sin(30+45)+sin(30-45))/(cos(60)*2.0^2.0))", 0);
//        System.out.println("1.52 17 - expected output");
//        System.out.println();

//Errors
//        System.out.println("Errors");
//        solution.recurse("", 0); // exception
//        solution.recurse("    ", 0); // exception
    }

    public void recurse(final String expression, int countOperation) {
        //implement
        // удаляем пробелы
        String expr = expression.replace(" ", "");
        if (expr.isEmpty()) {
            System.out.println(" " + countOperation);
            return;
        }
        //Если выражение это только число, то выводим его на экран и завершаем работу
        try {
            Double d = Double.parseDouble(expr);
            if (d == -0d){
                d = 0d;
            }
            NumberFormat nf = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.ENGLISH));
            String result = nf.format(d);
            if(result.equals("-0")) {
                result = "0";
            }
            System.out.println(String.format("%s %d", result, countOperation));
            return;
        } catch (NumberFormatException ex) {

        }

        if (countOperation == 0) {
//            if (expr.startsWith("-(")) {
//                expr = "~1*" + expr.substring(1);
//                //expr = expression.replace("-(", "-1*(");
//                countOperation--;
//            }
            if (expr.startsWith("-sin")) {
                expr = "0-" + expr.substring(1);
            }
            if (expr.startsWith("-cos")) {
                expr = "0-" + expr.substring(1);
            }
            if (expr.startsWith("-tan")) {
                expr = "0-" + expr.substring(1);
            }

            if (expr.startsWith("-")) {
                expr = "~" + expr.substring(1);
                //expr = expression.replace("-(", "-1*(");
                //            countOperation--;
            }

            expr = expr.replace("--", "-~");
            expr = expr.replace("+-", "+~");
            expr = expr.replace("*-", "*~");
            expr = expr.replace("/-", "/~");
            expr = expr.replace("^-", "^~");
            expr = expr.replace("(-", "(~");
        }
        //ищем первое выражение в скобках
        int closeBracketIndex = expr.indexOf(')');
        int openBracketIndex = 0;
        String subExpr = expr;
        if (closeBracketIndex != -1) {//если closeBracketIndex = -1, то закрывающих скобок нет
            StringBuilder sbExpr = new StringBuilder(expr.substring(0, closeBracketIndex));
            openBracketIndex = closeBracketIndex - sbExpr.reverse().indexOf("(");
            subExpr = expr.substring(openBracketIndex, closeBracketIndex);
        }
        String result = calculate(subExpr, countOperation);
        String[] splitResult = result.split(";");
        String newExpr = splitResult[0];
        countOperation = Integer.parseInt(splitResult[1]);
        if (closeBracketIndex != -1) {
            newExpr = expr.substring(0, openBracketIndex - 1).concat(splitResult[0]).concat(expr.substring(closeBracketIndex + 1, expr.length()));
        }
        recurse(newExpr, countOperation);
    }

    private String calculate(String subExpr, int countOperation) {
        Pattern operatorsPattern = Pattern.compile("[*/+\\^\\~-]");
        Matcher matcher = operatorsPattern.matcher(subExpr);
        LinkedList<String> linkedList = new LinkedList<>();
        int start;
        int end = 0;
        while (matcher.find()) {
            start = matcher.start();
            if (start != 0) {
                String nextNumber = subExpr.substring(end, start);
                linkedList.add(nextNumber);
            }
            linkedList.add(matcher.group());
            end = matcher.end();
        }
        linkedList.add(subExpr.substring(end));
        //Если linkedList начинается с "-"
        if (linkedList.getFirst().equals("-")) {
            linkedList.remove(0);
            linkedList.set(0, "-" + linkedList.getFirst());
        }
        while (linkedList.contains("")) {
            int index = linkedList.indexOf("");
            if (linkedList.get(index + 1).equals("-")) {
                linkedList.set(index, "-".concat(linkedList.get(index + 2)));
                linkedList.remove(index + 2);
                linkedList.remove(index + 1);
//                countOperation++;
            } else if (linkedList.get(index + 1).equals("~")) {
                linkedList.set(index, "-".concat(linkedList.get(index + 2)));
                linkedList.remove(index + 2);
                linkedList.remove(index + 1);
                countOperation++;
            }
        }
        while (linkedList.contains("~")) {
            int index = linkedList.indexOf("~");
            linkedList.remove(index);
            linkedList.set(index, "-".concat(linkedList.get(index)));
            countOperation++;
        }

        while (linkedList.contains("sin")) {
            int index = linkedList.indexOf("sin");
            if (linkedList.get(index + 1).equals("-")) {
                linkedList.set(index, "sin-".concat(linkedList.get(index + 2)));
                linkedList.remove(index + 2);
                linkedList.remove(index + 1);
            }
        }
        while (linkedList.contains("cos")) {
            int index = linkedList.indexOf("cos");
            if (linkedList.get(index + 1).equals("-")) {
                linkedList.set(index, "cos-".concat(linkedList.get(index + 2)));
                linkedList.remove(index + 2);
                linkedList.remove(index + 1);
            }
        }
        while (linkedList.contains("tan")) {
            int index = linkedList.indexOf("tan");
            if (linkedList.get(index + 1).equals("-")) {
                linkedList.set(index, "tan-".concat(linkedList.get(index + 2)));
                linkedList.remove(index + 2);
                linkedList.remove(index + 1);
            }
        }

        for (int i = 0; i < linkedList.size(); i++) {
            String s = linkedList.get(i);
            if (s.startsWith("sin")) {
                double degree = Double.parseDouble(s.substring(3));
                double radians = degree * Math.PI / 180.0;
                linkedList.set(i, String.valueOf(Math.sin(radians)));
                countOperation++;
            }
            if (s.startsWith("cos")) {
                double degree = Double.parseDouble(s.substring(3));
                double radians = degree * Math.PI / 180.0;
                linkedList.set(i, String.valueOf(Math.cos(radians)));
                countOperation++;
            }
            if (s.startsWith("tan")) {
                double degree = Double.parseDouble(s.substring(3));
                double radians = degree * Math.PI / 180.0;
                linkedList.set(i, String.valueOf(Math.tan(radians)));
                countOperation++;
            }
        }

        while (linkedList.contains("^")) {
            int operationIndex = linkedList.indexOf("^");
            double firstNumber = Double.parseDouble(linkedList.get(operationIndex - 1));
            double secondNumber = Double.parseDouble(linkedList.get(operationIndex + 1));
            String result = String.valueOf(Math.pow(firstNumber, secondNumber));
            countOperation++;
            linkedList.set(operationIndex - 1, result);
            linkedList.remove(operationIndex + 1);
            linkedList.remove(operationIndex);
        }
        while (linkedList.contains("*") || linkedList.contains("/")) {
            int operationIndex1 = linkedList.indexOf("*");
            int operationIndex2 = linkedList.indexOf("/");
            if (operationIndex1 == -1) {
                operationIndex1 = Integer.MAX_VALUE;
            }
            if (operationIndex2 == -1) {
                operationIndex2 = Integer.MAX_VALUE;
            }
            int operationIndex = Math.min(operationIndex1, operationIndex2);
            String operation = linkedList.get(operationIndex);
            double firstNumber = Double.parseDouble(linkedList.get(operationIndex - 1));
            double secondNumber = Double.parseDouble(linkedList.get(operationIndex + 1));
            String result;
            if (operation.equals("*")) {
                result = String.valueOf(firstNumber * secondNumber);
            } else {
                result = String.valueOf(firstNumber / secondNumber);
            }
            countOperation++;
            linkedList.set(operationIndex - 1, result);
            linkedList.remove(operationIndex + 1);
            linkedList.remove(operationIndex);
        }
        while (linkedList.contains("+") || linkedList.contains("-")) {
            int operationIndex1 = linkedList.indexOf("+");
            int operationIndex2 = linkedList.indexOf("-");
            if (operationIndex1 == -1) {
                operationIndex1 = Integer.MAX_VALUE;
            }
            if (operationIndex2 == -1) {
                operationIndex2 = Integer.MAX_VALUE;
            }
            int operationIndex = Math.min(operationIndex1, operationIndex2);
            String operation = linkedList.get(operationIndex);
            double firstNumber = Double.parseDouble(linkedList.get(operationIndex - 1));
            double secondNumber = Double.parseDouble(linkedList.get(operationIndex + 1));
            String result;
            if (operation.equals("+")) {
                result = String.valueOf(firstNumber + secondNumber);
            } else {
                result = String.valueOf(firstNumber - secondNumber);
            }
            countOperation++;
            linkedList.set(operationIndex - 1, result);
            linkedList.remove(operationIndex + 1);
            linkedList.remove(operationIndex);
        }
        return linkedList.getFirst() + ";" + countOperation;
    }

    public Solution() {
        //don't delete
    }
}
