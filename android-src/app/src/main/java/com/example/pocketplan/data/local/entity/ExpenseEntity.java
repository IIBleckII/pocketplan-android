package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.time.LocalDate;

@Entity(tableName = "expenses")
public class ExpenseEntity {
    @PrimaryKey
    private int id;
    private LocalDate date;
    private long amount;
    private int budgetCategoryId;

}
