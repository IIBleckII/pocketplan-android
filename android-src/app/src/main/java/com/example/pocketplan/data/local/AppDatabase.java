package com.example.pocketplan.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.pocketplan.data.local.dao.BudgetCategoryDao;
import com.example.pocketplan.data.local.dao.ExpenseDao;
import com.example.pocketplan.data.local.dao.IncomeCategoryDao;
import com.example.pocketplan.data.local.dao.IncomeDao;
import com.example.pocketplan.data.local.dao.LedgerEntryDao;
import com.example.pocketplan.data.local.entity.BudgetCategoryEntity;
import com.example.pocketplan.data.local.entity.ExpenseEntity;
import com.example.pocketplan.data.local.entity.IncomeCategoryEntity;
import com.example.pocketplan.data.local.entity.IncomeEntity;
import com.example.pocketplan.data.local.entity.LedgerEntryEntity;

@Database(
        entities = {
                BudgetCategoryEntity.class,
                IncomeCategoryEntity.class,
                IncomeEntity.class,
                ExpenseEntity.class,
                LedgerEntryEntity.class
        },
        version = 1,
        exportSchema = false
)
@TypeConverters(Converters.class)
public abstract class AppDatabase extends RoomDatabase {
    public abstract BudgetCategoryDao budgetCategoryDao();
    public abstract ExpenseDao expenseDao();
    public abstract IncomeCategoryDao incomeCategoryDao();
    public abstract IncomeDao incomeDao();
    public abstract LedgerEntryDao ledgerEntryDao();

}