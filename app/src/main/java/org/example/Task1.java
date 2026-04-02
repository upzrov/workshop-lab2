package org.example;

import java.util.Random;

class Task1 {
    private int number4Digit;
    private int number5Digit;
    private int sum4;
    private int sum5;

    public Task1() {
        Random random = new Random();

        number4Digit = 1000 + random.nextInt(9000);
        number5Digit = 10000 + random.nextInt(90000);

        sum4 = calculateDigitSum(String.valueOf(number4Digit));
        sum5 = calculateDigitSum(String.valueOf(number5Digit));
    }

    private int calculateDigitSum(String numberStr) {
        int sum = 0;
        for (char digitChar : numberStr.toCharArray()) {
            sum += Character.getNumericValue(digitChar);
        }
        return sum;
    }

    @Override
    public String toString() {
        int difference = sum4 - sum5;
        return "Four-digit number: " + number4Digit + "\n" +
               "Sum of digits: " + sum4 + "\n" +
               "Five-digit number: " + number5Digit + "\n" +
               "Sum of digits: " + sum5 + "\n" +
               "Difference of sums: " + difference;
    }
}
