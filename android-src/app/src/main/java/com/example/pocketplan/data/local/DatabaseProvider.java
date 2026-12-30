package com.example.pocketplan.data.local;

import android.content.Context;

import androidx.room.Room;

public final class DatabaseProvider {

    private static volatile AppDatabase INSTANCE;

    private DatabaseProvider() {
    }

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null){
            synchronized (DatabaseProvider.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "pocketplan_database").build();
                }
            }
        }
        return INSTANCE;
    }
}