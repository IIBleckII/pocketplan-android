package com.example.pocketplan.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.example.pocketplan.data.local.entity.ExpenseEntity;


@Dao
public interface ExpenseDao {
    @Insert
    void insert(ExpenseEntity expense);

    @Update
    void update(ExpenseEntity expense);

    @Delete
    void delete(ExpenseEntity expense);
}
