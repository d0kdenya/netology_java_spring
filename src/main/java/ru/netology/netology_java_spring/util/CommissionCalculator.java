package ru.netology.netology_java_spring.util;

public class CommissionCalculator {

    private CommissionCalculator() {
    }

    public static int calculateCommission(int amount) {
        return Math.max(amount / 100, 1);
    }
}