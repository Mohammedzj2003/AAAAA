package com.example.aaaaa;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;

import com.example.aaaaa.RoomDatabase.MyViewModel;
import com.example.aaaaa.RoomDatabase.Questions;
import com.example.aaaaa.databinding.ActivitySettingBinding;
import com.example.aaaaa.Other.MyJobService;

import java.util.List;

public class SettingActivity extends AppCompatActivity {
   ActivitySettingBinding binding;
    JobInfo info;
    JobScheduler scheduler;
    MediaPlayer player;
    public static final int CHANNEL_ID = 101;
    List<Questions>questions1;

    MyViewModel myViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding =ActivitySettingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        SharedPreferences sharedPref = getSharedPreferences(Const.FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();


        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        Questions questions = new  Questions();
                 int points = questions.getPoints();
                 int pattern_id = questions.getPattern_id();


        binding.nameTv.setText(sharedPref.getString("username",binding.nameTv.getText().toString()));








        binding.notifSw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (binding.notifSw.isChecked()) {
                    ComponentName componentName =
                            new ComponentName(getBaseContext(), MyJobService.class);
                    info = new JobInfo.Builder(CHANNEL_ID, componentName)
                            .setMinimumLatency(5000)
                            .build();
                    scheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
                    scheduler.schedule(info);
                } else {
                    JobScheduler scheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
                    scheduler.cancel(CHANNEL_ID);
                }
            }
        });









        binding.muscSw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b == true) {
                    player = MediaPlayer.create(getApplicationContext(), R.raw.phone);
                    player.start();
                } else {
                    player.stop();
                }
            }

    });



        binding.backIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        binding.intentProfilIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SettingActivity.this, ProfileActivity.class));
            }
        });


        binding.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                myViewModel.deleteQuestions(questions1.remove(points));
                myViewModel.deleteQuestions(questions1.remove(pattern_id));



            }
        });


    }


}