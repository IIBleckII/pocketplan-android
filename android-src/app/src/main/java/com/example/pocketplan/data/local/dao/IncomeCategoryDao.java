package com.example.pocketplan.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.example.pocketplan.data.local.entity.IncomeCategoryEntity;


@Dao
public interface IncomeCategoryDao {
    @Insert
    void insert(IncomeCategoryEntity category);

    @Update
    void update(IncomeCategoryEntity category);

    @Delete
    void delete(IncomeCategoryEntity category);
}
