package com.example.aaaaa.RoomDatabase;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Level.class,Questions.class}, version = 1, exportSchema = false)
public abstract class TheDatabase  extends RoomDatabase {
    public abstract LevelDao levelDao();
    public abstract QuestionDao questionDao();

        private static volatile TheDatabase INSTANCE;
        private static final int NUMBER_OF_THREADS = 4;
        static final ExecutorService databaseWriteExecutor =
                Executors.newFixedThreadPool(NUMBER_OF_THREADS);

        static TheDatabase getDatabase(final Context context) {
            if (INSTANCE == null) {
                synchronized (TheDatabase.class) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                        TheDatabase.class, "word_database")
                                .build();
                    }
                }
            }
            return INSTANCE;
        }

}
