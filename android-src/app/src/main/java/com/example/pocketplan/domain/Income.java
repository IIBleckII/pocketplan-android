package com.example.pocketplan.domain;

import java.time.LocalDate;

public class Income {
    private final int id;
    private final long amount;
    private final LocalDate date;
    private final int categoryID;
    private final IncomeType type;
    private final Integer budgetCategoryId;

    public Income(int id, long amount, LocalDate date, int categoryID, IncomeType type, Integer budgetCategoryId) {
        if (id < 0){
            throw new IllegalArgumentException("Id cannot be negative");
        }
        if (amount <= 0){
            throw new IllegalArgumentException("The amount cannot be negative or zero");
        }
        if (date == null){
            throw new IllegalArgumentException("Date cannot be null");
        }
        if (categoryID < 0){
            throw new IllegalArgumentException("Category id cannot be negative");
        }
        if (type == null){
            throw new IllegalArgumentException("Income type cannot be null");
        }
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.categoryID = categoryID;
        this.type = type;
        if (type == IncomeType.EXTRA && budgetCategoryId == null){
            throw new IllegalArgumentException("Budget category id cannot be null if the income type is extra");
        } else {
            if (budgetCategoryId != null && budgetCategoryId < 0){
                throw new IllegalArgumentException("Budget category id cannot be negative");
            }
        }
        this.budgetCategoryId = budgetCategoryId;
    }

    public int getId() {
        return id;
    }
    public long getAmount() {
        return amount;
    }
    public LocalDate getDate() {
        return date;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public IncomeType getType() {
        return type;
    }

    public Integer getBudgetCategoryId() {
        return budgetCategoryId;
    }
}
