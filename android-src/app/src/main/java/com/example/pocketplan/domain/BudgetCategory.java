package com.example.pocketplan.domain;

public class BudgetCategory {
    private int id;
    private String name;
    private boolean isActive;
    private AllocationType allocationType;
    private long allocationValue;
    private boolean isAccumulative;
    private boolean automaticExpense;
    private long automaticExpenseValue;
    private Long maximumLimit;
    private int remainingMoneyId;

    public BudgetCategory(int id, String name, boolean isActive, AllocationType allocationType, long allocationValue, boolean isAccumulative, boolean automaticExpense, long automaticExpenseValue, Long maximumLimit, int remainingMoneyId) {
        if (id < 0){
            throw new IllegalArgumentException("ID cannot be negative");
        }
        this.id = id;
        setName(name);
        setActive(isActive);
        setAllocationType(allocationType);
        setAllocationValue(allocationValue);
        setAccumulative(isAccumulative);
        setAutomaticExpense(automaticExpense);
        setAutomaticExpenseValue(automaticExpenseValue);
        setMaximumLimit(maximumLimit);
        setRemainingMoneyId(remainingMoneyId);
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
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
        if (allocationType == null){
            throw new IllegalArgumentException("Allocation type cannot be null");
        }
        if (allocationType != this.allocationType) {
            allocationValue = 0;
        }
        this.allocationType = allocationType;

    }
    public long getAllocationValue() {
        return allocationValue;
    }
    public void setAllocationValue(long allocationValue) {
        if (allocationValue < 0){
            throw new IllegalArgumentException("Allocation value cannot be negative");
        }
        if (allocationType == AllocationType.PERCENTAGE && allocationValue > 100) {
            throw new IllegalArgumentException("Percentage cannot exceed 100");
        }
        this.allocationValue = allocationValue;
    }
    public boolean isAccumulative() {
        return isAccumulative;
    }
    public void setAccumulative(boolean accumulative) {
        isAccumulative = accumulative;
        if (!accumulative) {
            maximumLimit = null;
        }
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
        if (automaticExpenseValue < 0){
            throw new IllegalArgumentException("Automatic expense value cannot be negative");
        }
        this.automaticExpenseValue = automaticExpenseValue;
    }
    public Long getMaximumLimit() {
        return maximumLimit;
    }
    public void setMaximumLimit(Long maximumLimit) {
        if (maximumLimit != null && maximumLimit < 0){
            throw new IllegalArgumentException("Maximum limit cannot be negative");
        }
        else if (!isAccumulative){
            maximumLimit = null;
        }
        this.maximumLimit = maximumLimit;
    }
    public int getRemainingMoneyId() {
        return remainingMoneyId;
    }
    public void setRemainingMoneyId(int remainingMoneyId) {
        if (remainingMoneyId < 0){
            throw new IllegalArgumentException("Remaining money ID cannot be negative");
        } else if (remainingMoneyId == id) {
            throw new IllegalArgumentException("Remaining money ID cannot be its own ID");
        }
        this.remainingMoneyId = remainingMoneyId;
    }
}
