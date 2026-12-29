package com.example.pocketplan.domain;

public class BudgetCategory {
    private final int id;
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

    public BudgetCategory(int id, String name, boolean isActive, AllocationType allocationType, long allocationValue, boolean isAccumulative, boolean automaticExpense, long automaticExpenseValue, MaximumLimitType maximumLimitType, MaximumLimitBehavior maximumLimitBehavior, Long maximumLimit, Integer remainingMoneyId, Integer parentId, String iconName, String key, boolean isSystem, boolean isArchived) {
        if (id < 0){
            throw new IllegalArgumentException("ID cannot be negative");
        }
        this.id = id;
        setName(name);
        this.isActive = isActive;
        setAllocationType(allocationType);
        setAllocationValue(allocationValue);
        setAccumulative(isAccumulative);
        this.automaticExpense = automaticExpense;
        setAutomaticExpenseValue(automaticExpenseValue);
        setMaximumLimitType(maximumLimitType);
        setMaximumLimitBehavior(maximumLimitBehavior);
        setMaximumLimit(maximumLimit);
        validateMaximumLimitAttributes();
        setRemainingMoneyId(remainingMoneyId);
        setParentId(parentId);
        setIconName(iconName);
        this.isSystem = isSystem;
        setKey(key);
        this.isArchived = isArchived;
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
            maximumLimitBehavior = null;
            maximumLimitType = null;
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

    public MaximumLimitType getMaximumLimitType() {
        return maximumLimitType;
    }

    public void setMaximumLimitType(MaximumLimitType maximumLimitType) {
        if (maximumLimitType != this.maximumLimitType && maximumLimitType != null) {
            maximumLimit = 0L;
        }
        if (!isAccumulative){
            maximumLimitType = null;
        }
        this.maximumLimitType = maximumLimitType;
    }

    public MaximumLimitBehavior getMaximumLimitBehavior() {
        return maximumLimitBehavior;
    }

    public void setMaximumLimitBehavior(MaximumLimitBehavior maximumLimitBehavior) {
        if (!isAccumulative){
            maximumLimitBehavior = null;
        }
        this.maximumLimitBehavior = maximumLimitBehavior;
    }

    public Long getMaximumLimit() {
        return maximumLimit;
    }
    public void setMaximumLimit(Long maximumLimit) {
        if (maximumLimit != null && maximumLimit < 0){
            throw new IllegalArgumentException("Maximum limit cannot be negative");
        }
        if (!isAccumulative){
            maximumLimit = null;
        }
        this.maximumLimit = maximumLimit;
    }

    public Integer getRemainingMoneyId() {
        return remainingMoneyId;
    }
    public void setRemainingMoneyId(Integer remainingMoneyId) {
        if (remainingMoneyId != null) {
            if (remainingMoneyId < 0) {
                throw new IllegalArgumentException("Remaining money ID cannot be negative");
            } else if (remainingMoneyId == id) {
                throw new IllegalArgumentException("Remaining money ID cannot be its own ID");
            }
        }
        this.remainingMoneyId = remainingMoneyId;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        if (parentId != null){
            if (parentId < 0){
                throw new IllegalArgumentException("Parent Category ID cannot be negative");
            } else if (parentId == id) {
                throw new IllegalArgumentException("Parent Category ID cannot be its own ID");
            }
        }
        this.parentId = parentId;
    }

    public String getIconName() {
        return iconName;
    }

    public void setIconName(String iconName) {
        if (iconName == null || iconName.trim().isEmpty()){
            throw new IllegalArgumentException("Icon name cannot be empty");
        }
        this.iconName = iconName.trim();
    }
    private void validateMaximumLimitAttributes(){
        if (maximumLimit == null){
            if (maximumLimitType != null){
                throw new IllegalArgumentException("If maximum limit is null, then the type needs to be null");
            }
            if (maximumLimitBehavior != null){
                throw new IllegalArgumentException("If maximum limit is null, then the behavior needs to be null");
            }
        }else {
            if (maximumLimitType == null){
                throw new IllegalArgumentException("If maximum limit is not null, then the type cannot be null");
            }
            if (maximumLimitBehavior == null){
                throw new IllegalArgumentException("If maximum limit is not null, then the behavior cannot be null");
            }
        }
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        if (isSystem && (key == null || key.trim().isEmpty())){
            throw new IllegalArgumentException("Key cannot be null or empty if it is a system category");
        }
        this.key = key == null ? null : key.trim();
    }

    public boolean isSystem() {
        return isSystem;
    }

    public boolean isArchived() {
        return isArchived;
    }

    public void setArchived(boolean archived) {
        isArchived = archived;
    }
}
