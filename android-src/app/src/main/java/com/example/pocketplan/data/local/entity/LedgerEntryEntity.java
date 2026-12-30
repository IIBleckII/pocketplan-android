package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.pocketplan.domain.LedgerEntryKind;

import java.time.LocalDate;

@Entity(tableName = "ledger_entries",
    indices = {
        @Index("budgetCategoryId"),
        @Index("incomeId"),
        @Index("expenseId")
    },
    foreignKeys = {
        @ForeignKey(
            entity = BudgetCategoryEntity.class,
            parentColumns = "id",
            childColumns = "budgetCategoryId",
            onDelete = ForeignKey.RESTRICT
        ),
        @ForeignKey(
            entity = IncomeEntity.class,
            parentColumns = "id",
            childColumns = "incomeId",
            onDelete = ForeignKey.RESTRICT
        ),
        @ForeignKey(
            entity = ExpenseEntity.class,
            parentColumns = "id",
            childColumns = "expenseId",
            onDelete = ForeignKey.RESTRICT
        )
    }
)
public class LedgerEntryEntity {
    @PrimaryKey
    private int id;
    private int budgetCategoryId;
    private long amount;
    private LocalDate date;
    private LedgerEntryKind kind;
    private Integer incomeId;
    private Integer expenseId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public void setBudgetCategoryId(int budgetCategoryId) {
        this.budgetCategoryId = budgetCategoryId;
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

    public LedgerEntryKind getKind() {
        return kind;
    }

    public void setKind(LedgerEntryKind kind) {
        this.kind = kind;
    }

    public Integer getIncomeId() {
        return incomeId;
    }

    public void setIncomeId(Integer incomeId) {
        this.incomeId = incomeId;
    }

    public Integer getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(Integer expenseId) {
        this.expenseId = expenseId;
    }
}
