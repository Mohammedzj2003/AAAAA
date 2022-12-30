package com.example.aaaaa;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;

import com.example.aaaaa.Other.TabAdapter;
import com.example.aaaaa.RoomDatabase.Questions;
import com.example.aaaaa.app.PatternName;
import com.example.aaaaa.databinding.ActivityLevelBinding;

import java.util.ArrayList;

public class LevelActivity extends AppCompatActivity {
  ActivityLevelBinding binding;
    ArrayList<Fragment> fragments;
    TabAdapter adapter;
    private static final long START_TIME_IN_MILLIS = 600000;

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
        binding.VP.setUserInputEnabled(false);


binding.skipBt.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(
                LevelActivity.this);

        alertDialog2.setTitle("تخطي");

        alertDialog2.setMessage("هل انت متأكد من صرف 5 نقاط؟");

        alertDialog2.setPositiveButton("نعم",
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                });
        alertDialog2.setNegativeButton("لا",
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                        dialog.cancel();
                    }
                });

        alertDialog2.show();


    }
});








    }
}