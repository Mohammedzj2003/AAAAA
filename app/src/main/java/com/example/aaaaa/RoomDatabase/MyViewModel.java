package com.example.aaaaa.RoomDatabase;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;


import java.util.List;

public class MyViewModel extends AndroidViewModel {
    private MyRepository repository;
    public MyViewModel(@NonNull Application application) {
        super(application);
        repository = new MyRepository(application);
    }
    public void insertLevel(Level level){
        repository.insertLevel(level);
    }
    public void deleteLevel(Level level){
        repository.deleteLevel(level);
    }
    public void updateLevel(Level level){
        repository.updateLevel(level);
    }
    public LiveData<List<Level>> getAlllevel() {
        return repository.getAlllevels();
    }

    public void insertQuestions(Questions questions){
        repository.insertQuestions(questions);
    }
    public void deleteQuestions(Questions questions){
        repository.deleteQuestions(questions);
    }
    public void updateQuestions(Questions questions){
        repository.updateQuestions(questions);
    }
    public LiveData<List<Questions>> getAllQuestions() {
        return repository.getAllQuestions();
    }
    public LiveData<List<Questions>> getAllPuzzleOfLevel_no(int level_no) {
        return repository.getAllPuzzleOfLevel_no(level_no);
    }

}
