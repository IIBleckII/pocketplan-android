package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "income_categories",
    indices = @Index("defaultBudgetCategoryId"),
    foreignKeys = @ForeignKey(
        entity = BudgetCategoryEntity.class,
        parentColumns = "id",
        childColumns = "defaultBudgetCategoryId",
        onDelete = ForeignKey.RESTRICT
    )
)
public class IncomeCategoryEntity {
    @PrimaryKey
    private int id;
    private String name;
    private Integer defaultBudgetCategoryId;
    private boolean isSystem;
    private String key;
    private boolean isArchived;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDefaultBudgetCategoryId() {
        return defaultBudgetCategoryId;
    }

    public void setDefaultBudgetCategoryId(Integer defaultBudgetCategoryId) {
        this.defaultBudgetCategoryId = defaultBudgetCategoryId;
    }

    public boolean isSystem() {
        return isSystem;
    }

    public void setSystem(boolean system) {
        isSystem = system;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public boolean isArchived() {
        return isArchived;
    }

    public void setArchived(boolean archived) {
        isArchived = archived;
    }
}
