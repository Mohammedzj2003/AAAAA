package com.example.aaaaa;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.example.aaaaa.databinding.ActivityProfileBinding;

public class ProfileActivity extends AppCompatActivity {
   ActivityProfileBinding binding;
    String name = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        SharedPreferences sharedPref = getSharedPreferences(Const.FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();




        binding.nameTv.setText(sharedPref.getString("username",binding.nameTv.getText().toString()));
        binding.emailTv.setText(sharedPref.getString("email",binding.emailTv.getText().toString()));
        binding.FmTv.setText(sharedPref.getString("maleandfemail",binding.FmTv.getText().toString()));
        binding.date1.setText(sharedPref.getString("date",binding.date1.getText().toString()));
        binding.spinner1.setText(sharedPref.getString("spinner",binding.spinner1.getText().toString()));
        editor.apply();

        binding.updateEd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getBaseContext(),EditProfActivity.class));
            }
        });

        binding.backIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                finish();
            }
        });

    }
}