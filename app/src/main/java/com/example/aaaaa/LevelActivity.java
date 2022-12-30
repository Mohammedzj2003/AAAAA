package com.example.aaaaa;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;

import com.example.aaaaa.Other.TabAdapter;
import com.example.aaaaa.RoomDatabase.Questions;
import com.example.aaaaa.app.PatternName;
import com.example.aaaaa.databinding.ActivityLevelBinding;

import java.util.ArrayList;

public class LevelActivity extends AppCompatActivity {
  ActivityLevelBinding binding;
    ArrayList<Fragment> fragments;
    TabAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLevelBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Questions questions = new Questions();
        int id = questions.getId_forDatabase();
        String title = questions.getTitle();
        String answer_1 = questions.getAnswer_1();
        String answer_2 = questions.getAnswer_2();
        String answer_3 = questions.getAnswer_3();
        String answer_4 = questions.getAnswer_4();
        String true_answer = questions.getTrue_answer();
        int points = questions.getPoints();
        int duration = questions.getDuration();
        String hint = questions.getHint();
        int pattern_id = questions.getPattern_id();


        if (pattern_id == PatternName.PatternTrueOrFalse) {
             Q1Fragment.newInstance(id, title, true_answer, hint, points, duration);
        } else if (questions.getPattern_id() == PatternName.PatternChoose) {
             Q2Fragment.newInstance(id, title, answer_1, answer_2, answer_3, answer_4, true_answer, hint, points, duration);

        } else if (questions.getPattern_id() == PatternName.PatternText) {
             Q3Fragment.newInstance(id, title, true_answer, hint, points, duration);


        }


        fragments = new ArrayList<>();

        fragments.add(Q1Fragment.newInstance(id, title, true_answer, hint, points, duration));
        fragments.add(Q2Fragment.newInstance(id, title, answer_1, answer_2, answer_3, answer_4, true_answer, hint, points, duration));
        fragments.add(Q3Fragment.newInstance(id, title, true_answer, hint, points, duration));


        adapter = new TabAdapter(LevelActivity.this,fragments);
        binding.VP.setAdapter(adapter);


        binding.VP.setCurrentItem(0,true);





    }



    public Fragment createFragment(int position) {

        return null;

    }
}