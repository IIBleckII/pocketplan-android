package com.example.pocketplan.domain;

import java.time.LocalDate;

public class Expense {
    private final int id;
    private final LocalDate date;
    private final long amount;
    private final int budgetCategoryId;

    public Expense(int id, LocalDate date, long amount, int budgetCategoryId) {
        if (id < 0){
            throw new IllegalArgumentException("Id cannot be negative");
        }
        if (budgetCategoryId < 0){
            throw new IllegalArgumentException("Budget category id cannot be negative");
        }
        if (date == null){
            throw new IllegalArgumentException("Date cannot be null");
        }
        if (amount <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        this.id = id;
        this.date = date;
        this.amount = amount;
        this.budgetCategoryId = budgetCategoryId;
    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public long getAmount() {
        return amount;
    }
    public int getBudgetCategoryId() {
        return budgetCategoryId;
    }
}
