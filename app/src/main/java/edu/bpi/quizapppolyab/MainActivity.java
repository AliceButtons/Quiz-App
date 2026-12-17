package edu.bpi.quizapppolyab;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    TextView welcomeMessage;
    TextView easyTopScoreDisplay;
    TextView hardTopScoreDisplay;
    Button easyQuizButton;
    Button hardQuizButton;
    Button settingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        welcomeMessage = findViewById(R.id.welcome);
        easyTopScoreDisplay = findViewById(R.id.easyTop);
        hardTopScoreDisplay = findViewById(R.id.hardTop);
        easyQuizButton = findViewById(R.id.quizButton1);
        hardQuizButton = findViewById(R.id.quizButton2);
        settingsButton = findViewById(R.id.settings);

        SharedPreferences settingsFile = getSharedPreferences("prefs", MODE_PRIVATE);
        SharedPreferences topScoresFile = getSharedPreferences("scorePrefs", MODE_PRIVATE);

        String savedName = settingsFile.getString("nameKey","");
        boolean savedShow = settingsFile.getBoolean("showKey", false);
        int savedEasyScore = topScoresFile.getInt("easyScoreKey", 0);
        int savedHardScore = topScoresFile.getInt("hardScoreKey", 0);

        easyTopScoreDisplay.setText("Top Score: " + savedEasyScore + "/10");
        hardTopScoreDisplay.setText("Top Score: " + savedHardScore + "/6");

        welcomeMessage.setText("Welcome " + savedName + ", to");

        easyQuizButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent newActivity = new Intent(MainActivity.this, EasyQuiz.class);
                startActivity(newActivity);
            }
        });

        hardQuizButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent newActivity = new Intent(MainActivity.this, HardQuiz.class);
                startActivity(newActivity);
            }
        });

        settingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent newActivity = new Intent(MainActivity.this, SettingsActivity.class);
                startActivity(newActivity);
            }
        });
    }
}