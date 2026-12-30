package com.example.pocketplan.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.pocketplan.domain.AllocationType;
import com.example.pocketplan.domain.MaximumLimitBehavior;
import com.example.pocketplan.domain.MaximumLimitType;

@Entity(tableName = "budget_categories",
    indices = {
        @Index("parentId"),
        @Index("remainingMoneyId")
    },
    foreignKeys = {
        @ForeignKey(
            entity = BudgetCategoryEntity.class,
            parentColumns = "id",
            childColumns = "parentId",
            onDelete = ForeignKey.RESTRICT
        ),
        @ForeignKey(
            entity = BudgetCategoryEntity.class,
            parentColumns = "id",
            childColumns = "remainingMoneyId",
            onDelete = ForeignKey.SET_NULL
        )
    }
)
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

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public AllocationType getAllocationType() {
        return allocationType;
    }

    public void setAllocationType(AllocationType allocationType) {
        this.allocationType = allocationType;
    }

    public long getAllocationValue() {
        return allocationValue;
    }

    public void setAllocationValue(long allocationValue) {
        this.allocationValue = allocationValue;
    }

    public boolean isAccumulative() {
        return isAccumulative;
    }

    public void setAccumulative(boolean accumulative) {
        isAccumulative = accumulative;
    }

    public boolean isAutomaticExpense() {
        return automaticExpense;
    }

    public void setAutomaticExpense(boolean automaticExpense) {
        this.automaticExpense = automaticExpense;
    }

    public long getAutomaticExpenseValue() {
        return automaticExpenseValue;
    }

    public void setAutomaticExpenseValue(long automaticExpenseValue) {
        this.automaticExpenseValue = automaticExpenseValue;
    }

    public MaximumLimitType getMaximumLimitType() {
        return maximumLimitType;
    }

    public void setMaximumLimitType(MaximumLimitType maximumLimitType) {
        this.maximumLimitType = maximumLimitType;
    }

    public MaximumLimitBehavior getMaximumLimitBehavior() {
        return maximumLimitBehavior;
    }

    public void setMaximumLimitBehavior(MaximumLimitBehavior maximumLimitBehavior) {
        this.maximumLimitBehavior = maximumLimitBehavior;
    }

    public Long getMaximumLimit() {
        return maximumLimit;
    }

    public void setMaximumLimit(Long maximumLimit) {
        this.maximumLimit = maximumLimit;
    }

    public Integer getRemainingMoneyId() {
        return remainingMoneyId;
    }

    public void setRemainingMoneyId(Integer remainingMoneyId) {
        this.remainingMoneyId = remainingMoneyId;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public String getIconName() {
        return iconName;
    }

    public void setIconName(String iconName) {
        this.iconName = iconName;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public boolean isSystem() {
        return isSystem;
    }

    public void setSystem(boolean system) {
        isSystem = system;
    }

    public boolean isArchived() {
        return isArchived;
    }

    public void setArchived(boolean archived) {
        isArchived = archived;
    }
}
