package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.pocketplan.domain.AllocationType;
import com.example.pocketplan.domain.MaximumLimitBehavior;
import com.example.pocketplan.domain.MaximumLimitType;

@Entity(tableName = "budget_categories")
public class BudgetCategoryEntity {
    @PrimaryKey
    private int id;
    private String name;
    private boolean isActive;
    private AllocationType allocationType;
    private long allocationValue;
    private boolean isAccumulative;
    private boolean automaticExpense;
    private long automaticExpenseValue;
    private MaximumLimitType maximumLimitType;
    private MaximumLimitBehavior maximumLimitBehavior;
    private Long maximumLimit;
    private Integer remainingMoneyId;
    private Integer parentId;
    private String iconName;
    private String key;
    private boolean isSystem;
    private boolean isArchived;
}
