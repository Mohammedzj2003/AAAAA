package com.example.aaaaa;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.Toast;

import com.example.aaaaa.databinding.ActivityEditProfBinding;

import java.util.Calendar;

public class EditProfActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    ActivityEditProfBinding binding;
    ArrayAdapter<CharSequence> adapter;
    DatePickerDialog.OnDateSetListener setListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEditProfBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Calendar calendar1 = Calendar.getInstance();
        final int year = calendar1.get(Calendar.YEAR);
        final int month = calendar1.get(Calendar.MONTH);
        final int day = calendar1.get(Calendar.DAY_OF_MONTH);

        SharedPreferences sharedPref = getSharedPreferences("mzj", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();


        ActivityResultLauncher resultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {

                        if (result.getResultCode() == RESULT_OK) {
                            Intent in = result.getData();
                            Bitmap bi = (Bitmap) in.getExtras().get("data");
                            Toast.makeText(EditProfActivity.this, "" + bi, Toast.LENGTH_SHORT).show();
                        }

                    }
                }
        );


        binding.save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (binding.email.getText().toString().isEmpty()) {
                    Toast.makeText(EditProfActivity.this, "Enter your Email Address", Toast.LENGTH_SHORT).show();
                } else if (binding.userName.getText().toString().isEmpty()) {
                    Toast.makeText(EditProfActivity.this, "Enter your User Name", Toast.LENGTH_SHORT).show();
                } else if (binding.password.getText().toString().isEmpty()) {
                    Toast.makeText(EditProfActivity.this, "Enter your password", Toast.LENGTH_SHORT).show();
                } else if (binding.rePassword.getText().toString().isEmpty()) {
                    Toast.makeText(EditProfActivity.this, "Enter the Re Password", Toast.LENGTH_SHORT).show();
                } else if (binding.password.getText().toString().equals(binding.rePassword.getText().toString())) {

                    if (binding.male.isChecked()) {
                        editor.putString("maleandfemail", "male");
                        editor.putString("email", binding.email.getText().toString());
                        editor.putString("username", binding.userName.getText().toString());
                        editor.putString("password", binding.password.getText().toString());
                        editor.putString("date",binding.date1.getText().toString());
                        editor.putString("spinner",binding.spinner1.getTransitionName());

                        editor.apply();
                        Intent intent = new Intent(getApplicationContext(), ProfileActivity.class);
                        startActivity(intent);
                    } else if (binding.female.isChecked()) {
                        editor.putString("maleandfemail", "female");
                        editor.putString("email", binding.email.getText().toString());
                        editor.putString("username", binding.userName.getText().toString());
                        editor.putString("password", binding.password.getText().toString());
                        editor.putString("date",binding.date1.getText().toString());
                        editor.putString("spinner",binding.spinner1.getTransitionName());

                        editor.apply();
                        Intent intent = new Intent(getApplicationContext(), ProfileActivity.class);
                        startActivity(intent);
                        finish();
                    }
                }

            }
        });


        binding.date1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(EditProfActivity.this,
                        android.R.style.Theme_Holo_Dialog_MinWidth, setListener, year, month, day);
                datePickerDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                datePickerDialog.show();
            }
        });

        setListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int dayOfMonth) {
                month = month + 1;
                String date = day + "/" + month + "/" + year;
                binding.date1.setText(date);
            }
        };


        adapter = ArrayAdapter.createFromResource(this, R.array.CountryArray,
                android.R.layout.simple_spinner_item);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinner1.setAdapter(adapter);

        binding.spinner1.setOnItemSelectedListener(this);


    }



    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        if (i == 0) {
        } else {
            String choice = adapterView.getItemAtPosition(i).toString();
            Toast.makeText(EditProfActivity.this, "" + choice, Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }


    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);

    }
}