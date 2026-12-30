package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.pocketplan.domain.LedgerEntryKind;

import java.time.LocalDate;

@Entity(tableName = "ledger_entries")
public class LedgerEntryEntity {
    @PrimaryKey
    private int id;
    private int budgetCategoryId;
    private long amount;
    private LocalDate date;
    private LedgerEntryKind kind;
    private Integer incomeId;
    private Integer expenseId;
}
