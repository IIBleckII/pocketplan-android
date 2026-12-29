package com.example.pocketplan.domain;

public class IncomeCategory {
    private int id;
    private String name;
    private Integer defaultDestinationCategoryId;
    private boolean isSystemCategory;

    public IncomeCategory(int id, String name, Integer defaultDestinationCategoryId, boolean isSystemCategory) {
        if (id < 0){
            throw new IllegalArgumentException("Id cannot be negative");
        }
        this.id = id;
        setName(name);
        setDefaultDestinationCategoryId(defaultDestinationCategoryId);
        this.isSystemCategory = isSystemCategory;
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

    public Integer getDefaultDestinationCategoryId() {
        return defaultDestinationCategoryId;
    }

    public void setDefaultDestinationCategoryId(Integer defaultDestinationCategoryId) {
        if (defaultDestinationCategoryId == null){
            defaultDestinationCategoryId = 0;
        }
        if (defaultDestinationCategoryId < 0){
            throw new IllegalArgumentException("Default destination category id cannot be negative");
        }
        this.defaultDestinationCategoryId = defaultDestinationCategoryId;
    }

    public boolean isSystemCategory() {
        return isSystemCategory;
    }

    public void setSystemCategory(boolean systemCategory) {
        isSystemCategory = systemCategory;
    }
}
