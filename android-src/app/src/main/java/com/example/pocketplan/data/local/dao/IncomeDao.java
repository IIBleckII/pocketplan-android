package com.example.pocketplan.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.example.pocketplan.data.local.entity.IncomeEntity;

@Dao
public interface IncomeDao {
    @Insert
    void insert(IncomeEntity income);

    @Update
    void update(IncomeEntity income);

    @Delete
    void delete(IncomeEntity income);
}
