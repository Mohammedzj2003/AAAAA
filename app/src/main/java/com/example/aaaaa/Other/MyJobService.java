package com.example.aaaaa.Other;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.example.aaaaa.R;

public class MyJobService extends JobService {

    public  static final String CHANNEL_ID = "channel1";


    @Override
    public boolean onStartJob(JobParameters jobParameters) {
        NotificationChannel channel = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
             channel = new NotificationChannel
                    (CHANNEL_ID, "channel name", NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);


        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder
                (getBaseContext(), CHANNEL_ID);

        builder.setSmallIcon(R.drawable.hello);
        builder.setContentText("لنبدء التفكير");



        NotificationManagerCompat managerCompat =
                NotificationManagerCompat.from(getBaseContext());

        managerCompat.notify(1, builder.build());



        return false;
    }

    @Override
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
