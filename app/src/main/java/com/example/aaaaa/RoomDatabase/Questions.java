package com.example.aaaaa.RoomDatabase;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(foreignKeys = {@ForeignKey(entity = Level.class
        , parentColumns = {"level_no"}, childColumns = {"level_no_child"}
        , onUpdate = ForeignKey.CASCADE, onDelete = ForeignKey.CASCADE)})
public class Questions {
    @PrimaryKey
    int id_forDatabase;
    String title;
    String answer_1;
    String answer_2;
    String answer_3;
    String answer_4;
    String true_answer;
    int points;
    int level_no_child ;
    int duration;
    String hint;
    int pattern_id;


    public Questions() {
    }

    @Ignore
    public Questions(int id_forDatabase, String title, String answer_1, String answer_2, String answer_3, String answer_4, String true_answer, int points, int levelNo, int duration, String hint, int pattern_id) {
       this.id_forDatabase =id_forDatabase;
        this.title = title;
        this.answer_1 = answer_1;
        this.answer_2 = answer_2;
        this.answer_3 = answer_3;
        this.answer_4 = answer_4;
        this.true_answer = true_answer;
        this.points = points;
        this.level_no_child = levelNo;
        this.duration = duration;
        this.hint = hint;
        this.pattern_id = pattern_id;
    }


    public int getId_forDatabase() {
        return id_forDatabase;
    }

    public void setId_forDatabase(int id_forDatabase) {
        this.id_forDatabase = id_forDatabase;
    }



    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAnswer_1() {
        return answer_1;
    }

    public void setAnswer_1(String answer_1) {
        this.answer_1 = answer_1;
    }

    public String getAnswer_2() {
        return answer_2;
    }

    public void setAnswer_2(String answer_2) {
        this.answer_2 = answer_2;
    }

    public String getAnswer_3() {
        return answer_3;
    }

    public void setAnswer_3(String answer_3) {
        this.answer_3 = answer_3;
    }

    public String getAnswer_4() {
        return answer_4;
    }

    public void setAnswer_4(String answer_4) {
        this.answer_4 = answer_4;
    }

    public String getTrue_answer() {
        return true_answer;
    }

    public void setTrue_answer(String true_answer) {
        this.true_answer = true_answer;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getLevel_no_child() {
        return level_no_child;
    }

    public void setLevel_no_child(int level_no_child) {
        this.level_no_child = level_no_child;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getHint() {
        return hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public int getPattern_id() {
        return pattern_id;
    }

    public void setPattern_id(int pattern_id) {
        this.pattern_id = pattern_id;
    }
}
