package com.example.pocketplan.domain;

import java.time.LocalDate;

public class Income {
    private final int id;
    private long amount;
    private LocalDate date;
    private int categoryID;
    private IncomeType type;
    private Integer budgetCategoryId;

    public Income(int id, long amount, LocalDate date, int categoryID, IncomeType type, Integer budgetCategoryId) {
        if (id < 0){
            throw new IllegalArgumentException("Id cannot be negative");
        }
        this.id = id;
        setAmount(amount);
        setDate(date);
        setCategoryID(categoryID);
        setType(type);
        setBudgetCategoryId(budgetCategoryId);
    }

    public int getId() {
        return id;
    }
    public long getAmount() {
        return amount;
    }
    public void setAmount(long amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("The amount cannot be negative or zero");
        }
        this.amount = amount;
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

    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        if (categoryID < 0){
            throw new IllegalArgumentException("Category id cannot be negative");
        }
        this.categoryID = categoryID;
    }

    public IncomeType getType() {
        return type;
    }

    public void setType(IncomeType type) {
        if (type == null){
            throw new IllegalArgumentException("Income type cannot be null");
        }
        this.type = type;
    }

    public Integer getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public void setBudgetCategoryId(Integer budgetCategoryId) {
        if (type == IncomeType.EXTRA && budgetCategoryId == null){
            throw new IllegalArgumentException("Budget category id cannot be null if the income type is extra");
        } else {
            if (budgetCategoryId != null && budgetCategoryId < 0){
                throw new IllegalArgumentException("Budget category id cannot be negative");
            }
        }
        this.budgetCategoryId = budgetCategoryId;
    }
}
