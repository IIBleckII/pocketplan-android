package com.example.pocketplan.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.example.pocketplan.data.local.entity.LedgerEntryEntity;

@Dao
public interface LedgerEntryDao {
    @Insert
    void insert(LedgerEntryEntity entry);

    @Update
    void update(LedgerEntryEntity entry);

    @Delete
    void delete(LedgerEntryEntity entry);
}
