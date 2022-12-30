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
import android.widget.Toast;

import com.example.aaaaa.RoomDatabase.MyViewModel;
import com.example.aaaaa.databinding.ActivitySettingBinding;
import com.example.aaaaa.Other.MyJobService;
import com.example.aaaaa.shard.Shardpref;

public class SettingActivity extends AppCompatActivity {
   ActivitySettingBinding binding;
    JobInfo info;
    JobScheduler scheduler;
    MediaPlayer player;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding =ActivitySettingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        SharedPreferences sharedPref = getSharedPreferences(Const.FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();


        MyViewModel myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        binding.nameTv.setText(sharedPref.getString("username",binding.nameTv.getText().toString()));




//        if (Shardpref.getInstance().GetSound() == true)
//            binding.muscSw.setChecked(true);
//        else
//            binding.muscSw.setChecked(false);

        player = MediaPlayer.create(this, R.raw.phone);

        binding.notifSw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b == true) {
                    ComponentName componentName = new ComponentName(getBaseContext(), MyJobService.class);
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
                        info = new JobInfo.Builder(101, componentName)
                                .setPeriodic(60 * 60 * 1000, 5 * 60 * 100)
                                .build();

                    }
                    JobScheduler scheduler =
                            (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
                    scheduler.schedule(info);
                } else {
                    scheduler.cancel(101);
                    Toast.makeText(SettingActivity.this, "تم ايقاف الأشعارات", Toast.LENGTH_SHORT).show();

                }
            }
        });









        binding.muscSw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b == true){
                    Shardpref.getInstance().SetSound(b);
                    MediaPlayer mediaPlayer = MediaPlayer.create(getBaseContext(), R.raw.phone);
                    mediaPlayer.start();
                }else {
                    Shardpref.getInstance().SetSound(b);
                    MediaPlayer mediaPlayer = MediaPlayer.create(getBaseContext(), R.raw.phone);
                    mediaPlayer.stop();
                    mediaPlayer.release();
                }
            }
        });

        binding.muscSw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (binding.muscSw.isChecked() == true) {



                } else if (binding.muscSw.isChecked() == false) {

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



            }
        });


    }
}