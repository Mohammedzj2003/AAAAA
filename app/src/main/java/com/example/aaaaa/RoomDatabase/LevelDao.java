package com.example.aaaaa.RoomDatabase;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface LevelDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    public void insertLevel(Level level);

    @Delete
    public void deleteLevel(Level level);

    @Update
    public void updateLevel(Level level);

    @Query("Select * From Level ")
    LiveData<List<Level>> getAllLevels();

}
