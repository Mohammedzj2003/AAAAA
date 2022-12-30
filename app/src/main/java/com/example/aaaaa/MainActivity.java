package com.example.aaaaa;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import com.example.aaaaa.RoomDatabase.Level;
import com.example.aaaaa.RoomDatabase.MyViewModel;
import com.example.aaaaa.RoomDatabase.Questions;
import com.example.aaaaa.databinding.ActivityMainBinding;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {
 ActivityMainBinding binding;
 MyViewModel myViewModel ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        loadJSONFromAsset();
        readData();

        binding.startFL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, StartActivity.class));
            }
        });


        binding.settingFL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(MainActivity.this, SettingActivity.class));

            }
        });


        binding.exitBut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder alertDialog2 = new AlertDialog.Builder(
                        MainActivity.this);

                alertDialog2.setTitle("الخروج");

                alertDialog2.setMessage("هل انت متأكد من الخروج؟");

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
    public String loadJSONFromAsset() {
        String json;

        try {
            InputStream is = getBaseContext().getAssets().open("puzzleGameData.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return json;


    }

    void readData() {

        try {
            JSONArray levelArray = new JSONArray(loadJSONFromAsset());


            JSONObject levelObject = null;
            JSONObject questionObject = null;
            for (int i = 0; i < levelArray.length(); i++) {
                levelObject = levelArray.getJSONObject(i);

                int levelNo = levelObject.getInt("level_no");
                int unlock_points = levelObject.getInt("unlock_points");

                myViewModel.insertLevel(new Level(levelNo, unlock_points));


                JSONArray questionArray = levelObject.getJSONArray("questions");
                for (int j = 0; j < questionArray.length(); j++) {

                    Log.d("level", "onCreate: " + levelNo + "////" + unlock_points + "\n");


                    questionObject = questionArray.getJSONObject(j);
                    int idQ = questionObject.getInt("id");
                    String title = questionObject.getString("title");
                    String answer_1 = questionObject.getString("answer_1");
                    String answer_2 = questionObject.getString("answer_2");
                    String answer_3 = questionObject.getString("answer_3");
                    String answer_4 = questionObject.getString("answer_4");
                    String true_answer = questionObject.getString("true_answer");
                    int points = questionObject.getInt("points");
                    int duration = questionObject.getInt("duration");
                    String hint = questionObject.getString("hint");

                    Log.e("questionTitle", title);


                    JSONObject patternObject = questionObject.getJSONObject("pattern");
                    int pattern_id = patternObject.getInt("pattern_id");
                    String pattern_name = patternObject.getString("pattern_name");

                    myViewModel.insertQuestions(new Questions(idQ, title, answer_1, answer_2, answer_3, answer_4
                            , true_answer, points, levelNo, duration, hint, pattern_id));


                    Log.d("aa", "onCreate: " + pattern_id + "////" + pattern_name + "/////");


                }

            }

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
    }