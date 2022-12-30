package com.example.aaaaa.RoomDatabase;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class MyRepository {
    private LevelDao levelDao;
    private QuestionDao questionDao;

    MyRepository(Application application){
        TheDatabase db = TheDatabase.getDatabase(application);
        levelDao = db.levelDao();
        questionDao= db.questionDao();
    }
    void insertLevel(Level level) {
        TheDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                levelDao.insertLevel(level);
            }
        });
    }
    void deleteLevel(Level level) {
        TheDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                levelDao.deleteLevel(level);
            }
        });
    }
    void updateLevel(Level level) {
        TheDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                levelDao.updateLevel(level);
            }
        });
    }
    public LiveData<List<Level>> getAlllevels(){
        return levelDao.getAllLevels();

    }


    void insertQuestions(Questions questions) {
        TheDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                questionDao.insertQuestions(questions);
            }
        });
    }
    void deleteQuestions(Questions questions) {
        TheDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                questionDao.deleteQuestions(questions);
            }
        });
    }
    void updateQuestions(Questions questions) {
        TheDatabase.databaseWriteExecutor.execute(new Runnable() {
            @Override
            public void run() {
                questionDao.updateQuestions(questions);
            }
        });

    }

    public LiveData<List<Questions>>getAllQuestions(){
        return questionDao.getQuestions();
    }
    public LiveData<List<Questions>> getAllPuzzleOfLevel_no(int level_no){
        return questionDao.getAllPuzzleOfLevel_no(level_no);

    }


}
