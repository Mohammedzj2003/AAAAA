package com.example.aaaaa.shard;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.aaaaa.app.AppControllers;


public class Shardpref {

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;


    private static Shardpref instance;



    public static Shardpref getInstance() {
        if (instance == null) {
            instance = new Shardpref();
        }
        return instance;
    }

    private Shardpref() {
        sharedPreferences = AppControllers
                .getInstance().getSharedPreferences("mode", Context.MODE_PRIVATE);
    }







    public boolean SetNotify(boolean b) {
        editor = sharedPreferences.edit();
        editor.putBoolean("Notify", b);
        editor.apply();
        return b;
    }


    public boolean GetNotify() {
        editor = sharedPreferences.edit();
        boolean SwitchCompat_on_off = sharedPreferences.getBoolean("Notify", false);
        editor.apply();
        return SwitchCompat_on_off;
    }


    public boolean SetSound(boolean b) {
        editor = sharedPreferences.edit();
        editor.putBoolean("Sound", b);
        editor.apply();
        return b;
    }


    public boolean GetSound() {
        editor = sharedPreferences.edit();
        boolean SwitchCompat_on_off = sharedPreferences.getBoolean("Sound", false);
        editor.apply();
        return SwitchCompat_on_off;
    }



    public boolean isFirstTimeGame() {
        boolean ranBeforeGame = sharedPreferences.getBoolean("RanBeforeGame", false);
        if (!ranBeforeGame) {
            editor = sharedPreferences.edit();
            editor.putBoolean("RanBeforeGame", true);
            editor.apply();
        }
        return !ranBeforeGame;
    }

}