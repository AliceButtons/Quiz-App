package edu.bpi.quizapppolyab;

import android.os.Bundle;
import android.widget.TextView;

import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ScoreActivity extends AppCompatActivity{

    TextView scoreDisplay;
    TextView questions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.score_layout);

        Intent activity = getIntent();
        int score = activity.getIntExtra("F_SCORE", 0);
        int questionNumbers = activity.getIntExtra("QUESTION_A", 0);

        scoreDisplay = findViewById(R.id.scoreText);
        scoreDisplay.setText(Integer.toString(score));
        questions = findViewById(R.id.questionNum);
        questions.setText("/"+ questionNumbers);

    }
}
