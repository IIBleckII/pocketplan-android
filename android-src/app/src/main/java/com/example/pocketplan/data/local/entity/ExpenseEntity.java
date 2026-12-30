package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.time.LocalDate;

@Entity(tableName = "expenses",
    indices = @Index("budgetCategoryId"),
    foreignKeys = @ForeignKey(
        entity = BudgetCategoryEntity.class,
        parentColumns = "id",
        childColumns = "budgetCategoryId",
        onDelete = ForeignKey.RESTRICT
        )
)
public class ExpenseEntity {
    @PrimaryKey
    private int id;
    private LocalDate date;
    private long amount;
    private int budgetCategoryId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public int getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public void setBudgetCategoryId(int budgetCategoryId) {
        this.budgetCategoryId = budgetCategoryId;
    }
}
