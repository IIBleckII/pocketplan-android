package com.example.pocketplan.domain;

import java.time.LocalDate;

public class Income {
    private final int id;
    private long amount;
    private LocalDate date;
    private int categoryID;
    private IncomeType incomeType;
    private Integer destinationCategoryId;

    public Income(int id, long amount, LocalDate date, int categoryID, IncomeType incomeType, Integer destinationCategoryId) {
        if (id < 0){
            throw new IllegalArgumentException("Id cannot be negative");
        }
        this.id = id;
        setAmount(amount);
        setDate(date);
        setCategoryID(categoryID);
        setIncomeType(incomeType);
        setDestinationCategoryId(destinationCategoryId);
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

    public IncomeType getIncomeType() {
        return incomeType;
    }

    public void setIncomeType(IncomeType incomeType) {
        if (incomeType == null){
            throw new IllegalArgumentException("Income type cannot be null");
        }
        this.incomeType = incomeType;
    }

    public Integer getDestinationCategoryId() {
        return destinationCategoryId;
    }

    public void setDestinationCategoryId(Integer destinationCategoryId) {
        if (incomeType == IncomeType.EXTRA && destinationCategoryId == null){
            throw new IllegalArgumentException("Destination category id cannot be null if the income type is extra");
        } else {
            if (destinationCategoryId != null && destinationCategoryId < 0){
                throw new IllegalArgumentException("Destination category id cannot be negative");
            }
        }
        this.destinationCategoryId = destinationCategoryId;
    }
}
