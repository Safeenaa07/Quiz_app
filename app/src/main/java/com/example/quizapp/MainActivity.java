package com.example.quizapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    TextView tvQuestion;
    RadioGroup radioGroup;
    RadioButton r1, r2;
    Button btnSubmit;

    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuestion = findViewById(R.id.tvQuestion);
        radioGroup = findViewById(R.id.radioGroup);
        r1 = findViewById(R.id.r1);
        r2 = findViewById(R.id.r2);
        btnSubmit = findViewById(R.id.btnSubmit);

        tvQuestion.setText("What is Android?");
        r1.setText("Mobile OS");
        r2.setText("Database");

        btnSubmit.setOnClickListener(v -> {

            int selected = radioGroup.getCheckedRadioButtonId();

            if(selected == R.id.r1) {
                score++;
                Toast.makeText(this,
                        "Correct Answer",
                        Toast.LENGTH_SHORT).show();
            }
            else {
                Toast.makeText(this,
                        "Wrong Answer",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}