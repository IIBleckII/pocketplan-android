package com.example.pocketplan.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.example.pocketplan.data.local.entity.BudgetCategoryEntity;

@Dao
public interface BudgetCategoryDao {
    @Insert
    void insert(BudgetCategoryEntity category);

    @Update
    void update(BudgetCategoryEntity category);

    @Delete
    void delete(BudgetCategoryEntity category);
}
