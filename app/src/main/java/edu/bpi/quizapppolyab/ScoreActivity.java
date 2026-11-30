package edu.bpi.quizapppolyab;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import android.content.Intent;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ScoreActivity extends AppCompatActivity{

    TextView scoreDisplay;
    TextView questionAmount;
    Button resetQuiz;
    Button sendEmail;
    EditText userEmail;

    double score;

   @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.score_layout);

        Intent activity = getIntent();
        score = activity.getDoubleExtra("F_SCORE", 0.0);
        int amountOfQuestions = activity.getIntExtra("QUESTION_A", 0);

        scoreDisplay = findViewById(R.id.scoreText);
        scoreDisplay.setText(Double.toString(score));
        questionAmount = findViewById(R.id.questionNum);
        questionAmount.setText("/"+ amountOfQuestions);

        resetQuiz = findViewById(R.id.reset);

        resetQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent newActivity = new Intent(ScoreActivity.this, MainActivity.class);
                startActivity(newActivity);
            }
        });

        sendEmail = findViewById(R.id.emailButton);
        userEmail = findViewById(R.id.email);

        sendEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(TextUtils.isEmpty(userEmail.getText())){
                     Toast.makeText(ScoreActivity.this,"You need to enter your email",Toast.LENGTH_SHORT).show();
                }else{
                    Intent emailSend = new Intent(Intent.ACTION_SENDTO);
                    emailSend.setData(Uri.parse("mailto:"));
                    emailSend.putExtra(Intent.EXTRA_EMAIL, new String[]{userEmail.getText().toString()});
                    emailSend.putExtra(Intent.EXTRA_SUBJECT, " Poly Quiz Score");
                    emailSend.putExtra(Intent.EXTRA_TEXT, "I scored " + score + " out of " + amountOfQuestions + ".");
                    startActivity(emailSend);
                }
            }
        });
    }
}
