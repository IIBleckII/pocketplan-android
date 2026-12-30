package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.pocketplan.domain.IncomeType;

import java.time.LocalDate;

@Entity(tableName = "incomes")
public class IncomeEntity {
    @PrimaryKey
    private int id;
    private long amount;
    private LocalDate date;
    private int categoryID;
    private IncomeType type;
    private Integer budgetCategoryId;
}
