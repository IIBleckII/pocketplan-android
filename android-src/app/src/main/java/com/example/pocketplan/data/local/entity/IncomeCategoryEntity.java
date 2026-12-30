package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "income_categories")
public class IncomeCategoryEntity {
    @PrimaryKey
    private int id;
    private String name;
    private Integer defaultBudgetCategoryId;
    private boolean isSystem;
    private String key;
    private boolean isArchived;

}
