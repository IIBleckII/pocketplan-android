package com.example.pocketplan.domain;

public class IncomeCategory {
    private final int id;
    private String name;
    private Integer defaultBudgetCategoryId;
    private final boolean isSystem;
    private final String key;
    private boolean isArchived;

    public IncomeCategory(int id, String name, Integer defaultBudgetCategoryId, boolean isSystem,String key, boolean isArchived) {
        if (id < 0){
            throw new IllegalArgumentException("Id cannot be negative");
        }
        if (isSystem && (key == null || key.trim().isEmpty())){
            throw new IllegalArgumentException("Key cannot be null or empty if it is a system category");
        }
        this.id = id;
        setName(name);
        setDefaultBudgetCategoryId(defaultBudgetCategoryId);
        this.isSystem = isSystem;
        this.key = key == null ? null : key.trim();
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

    public Integer getDefaultBudgetCategoryId() {
        return defaultBudgetCategoryId;
    }

    public void setDefaultBudgetCategoryId(Integer defaultBudgetCategoryId) {
        if (defaultBudgetCategoryId == null){
            defaultBudgetCategoryId = 0;
        }
        if (defaultBudgetCategoryId < 0){
            throw new IllegalArgumentException("Default budget category id cannot be negative");
        }
        this.defaultBudgetCategoryId = defaultBudgetCategoryId;
    }

    public boolean isSystem() {
        return isSystem;
    }

    public String getKey() {
        return key;
    }
    public boolean isArchived() {
        return isArchived;
    }

    public void setArchived(boolean archived) {
        isArchived = archived;
    }
}
