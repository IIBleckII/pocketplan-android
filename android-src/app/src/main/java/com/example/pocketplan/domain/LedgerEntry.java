package com.example.pocketplan.domain;

import java.time.LocalDate;

public class LedgerEntry {
    private final int id;
    private final int budgetCategoryId;
    private final long amount;
    private final LocalDate date;
    private final LedgerEntryKind kind;
    private final Integer incomeId;
    private final Integer expenseId;

    public LedgerEntry(int id, int budgetCategoryId, long amount, LocalDate date, LedgerEntryKind kind, Integer incomeId, Integer expenseId) {
        if (id < 0){
            throw new IllegalArgumentException("Id cannot be negative");
        }
        if (budgetCategoryId < 0){
            throw new IllegalArgumentException("Budget category id cannot be negative");
        }
        if (date == null){
            throw new IllegalArgumentException("Date cannot be null");
        }
        if (kind == null){
            throw new IllegalArgumentException("Kind cannot be null");
        }
        if (kind == LedgerEntryKind.EXPENSE){
            if (amount >= 0) {
                throw new IllegalArgumentException("Expense amount must be negative");
            }
            if (incomeId != null){
                throw new IllegalArgumentException("Income id needs to be null if is an expense");
            }
            if (expenseId == null || expenseId < 0){
                throw new IllegalArgumentException("Expense id cannot be null or negative if it is an expense");
            }
        }else{
            if (amount <= 0) {
                throw new IllegalArgumentException("Income amount must be positive");
            }
            if (expenseId != null){
                throw new IllegalArgumentException("Expense id needs to be null if is an income");
            }
            if (incomeId == null || incomeId < 0){
                throw new IllegalArgumentException("Income id cannot be null or negative if it is an income");
            }
        }
        this.id = id;
        this.budgetCategoryId = budgetCategoryId;
        this.amount = amount;
        this.date = date;
        this.kind = kind;
        this.incomeId = incomeId;
        this.expenseId = expenseId;
    }

    public int getId() {
        return id;
    }

    public int getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public long getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public LedgerEntryKind getKind() {
        return kind;
    }

    public Integer getIncomeId() {
        return incomeId;
    }

    public Integer getExpenseId() {
        return expenseId;
    }
}