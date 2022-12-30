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
public interface QuestionDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    public void insertQuestions(Questions questions);

    @Delete
    public void deleteQuestions(Questions questions);

    @Update
    public void updateQuestions(Questions questions);

    @Query("Select * From Questions ")
    LiveData<List<Questions>> getQuestions();

    @Query("Select * From Questions where  level_no_child =:level_no")
    LiveData<List<Questions>> getAllPuzzleOfLevel_no(int level_no);


}
