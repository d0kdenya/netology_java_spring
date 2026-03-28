package ru.netology.netology_java_spring.model;

import lombok.Getter;

import java.util.concurrent.atomic.AtomicLong;

public class Card {
    @Getter
    private final String number;
    @Getter
    private final String validTill;
    @Getter
    private final String cvv;
    private final AtomicLong balance;

    public Card(String number, String validTill, String cvv, long balance) {
        this.number = number;
        this.validTill = validTill;
        this.cvv = cvv;
        this.balance = new AtomicLong(balance);
    }

    public long getBalanceValue() {
        return balance.get();
    }

    public void debit(long amount) {
        balance.addAndGet(-amount);
    }

    public void credit(long amount) {
        balance.addAndGet(amount);
    }
}