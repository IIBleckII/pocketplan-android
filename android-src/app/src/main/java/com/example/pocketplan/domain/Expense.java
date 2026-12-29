package com.example.pocketplan.domain;

import java.time.LocalDate;

public class Expense {
    private final int id;
    private LocalDate date;
    private long amount;
    private int budgetCategoryId;

    public Expense(int id, LocalDate date, long amount, int budgetCategoryId) {
        if (id < 0){
            throw new IllegalArgumentException("Id cannot be negative");
        }
        this.id = id;
        setDate(date);
        setAmount(amount);
        setBudgetCategoryId(budgetCategoryId);
    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date == null){
            throw new IllegalArgumentException("Date cannot be null");
        }
        this.date = date;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        this.amount = amount;
    }

    public int getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public void setBudgetCategoryId(int budgetCategoryId) {
        if (budgetCategoryId < 0){
            throw new IllegalArgumentException("Budget category id cannot be negative");
        }
        this.budgetCategoryId = budgetCategoryId;
    }
}
