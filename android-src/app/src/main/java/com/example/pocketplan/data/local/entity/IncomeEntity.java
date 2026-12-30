package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.pocketplan.domain.IncomeType;

import java.time.LocalDate;

@Entity(tableName = "incomes",
    indices = {
        @Index("budgetCategoryId"),
        @Index("categoryId")
    },
    foreignKeys = {
        @ForeignKey(
            entity = BudgetCategoryEntity.class,
            parentColumns = "id",
            childColumns = "budgetCategoryId",
            onDelete = ForeignKey.RESTRICT
        ),
        @ForeignKey(
            entity = IncomeCategoryEntity.class,
            parentColumns = "id",
            childColumns = "categoryId",
            onDelete = ForeignKey.RESTRICT
        )
    }
)
public class IncomeEntity {
    @PrimaryKey
    private int id;
    private long amount;
    private LocalDate date;
    private int categoryId;
    private IncomeType type;
    private Integer budgetCategoryId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public IncomeType getType() {
        return type;
    }

    public void setType(IncomeType type) {
        this.type = type;
    }

    public Integer getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public void setBudgetCategoryId(Integer budgetCategoryId) {
        this.budgetCategoryId = budgetCategoryId;
    }
}
