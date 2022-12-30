package com.example.aaaaa.Other;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.example.aaaaa.R;
import com.example.aaaaa.SplashScreener;

public class MyJobService extends JobService {

    public  static final String CHANNEL_ID = "channel1";


    @Override
    public boolean onStartJob(JobParameters jobParameters) {


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel
                    (CHANNEL_ID, "channelName", NotificationManager.IMPORTANCE_DEFAULT);
            //TODO: NotificationManager التشنيل لازم نعرف system عشان يشوف
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
        Intent intent = new Intent(getBaseContext(), SplashScreener.class);
        PendingIntent pi = PendingIntent.getActivity(getBaseContext()
                , 0, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(getBaseContext(), CHANNEL_ID);
        builder.setSmallIcon(R.drawable.hello);
        builder.setContentTitle("هيا نلعب");
        builder.setContentText("دعنا نفكر قليلا");
        builder.setPriority(NotificationCompat.PRIORITY_DEFAULT);
        builder.addAction(R.drawable.hello, "Go", pi);

        NotificationManagerCompat managerCompat = NotificationManagerCompat.from(getBaseContext());
        managerCompat.notify(1, builder.build());


        return true;
    }







    @Override
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

}



