package edu.bpi.quizapppolyab;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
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

public class EasyQuiz extends AppCompatActivity {

    TextView questionText;
    Button trueButton;
    Button falseButton;
    Button submitButton;
    Button hintButton;
    int score;
    int questionID;
    int selectedAnswer;
    List<Question> questionList;
    Question currentQuestion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_easy_quiz);

        Intent activity = getIntent();

        SharedPreferences settingsFile = getSharedPreferences("prefs", MODE_PRIVATE);
        boolean savedShow = settingsFile.getBoolean("showKey", false);

        questionText = findViewById(R.id.question);
        trueButton = findViewById(R.id.button1);
        falseButton = findViewById(R.id.button2);
        submitButton = findViewById(R.id.submit);
        hintButton = findViewById(R.id.hint);
        score = 0;
        questionID = 0;
        selectedAnswer = -1;

        questionList = new ArrayList<>();
        questionList.add(new Question(getString(R.string.easy_question1),1,"true", getString(R.string.easy_hint1)));
        questionList.add(new Question(getString(R.string.easy_question2),2,"false", getString(R.string.easy_hint2)));
        questionList.add(new Question(getString(R.string.easy_question3),1, "true", getString(R.string.easy_hint3)));
        questionList.add(new Question(getString(R.string.easy_question4),1,"true", getString(R.string.easy_hint4)));
        questionList.add(new Question(getString(R.string.easy_question5),2,"false", getString(R.string.easy_hint5)));

        questionText.setText(questionList.get(0).getQuestion());
        currentQuestion = questionList.get(questionID);

        hintButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(questionID <= questionList.size()-1){
                    score -= 1;
                    Intent newActivity = new Intent(EasyQuiz.this, ViewHintActivity.class);
                    newActivity.putExtra("HINT", currentQuestion.getHint());
                    startActivity(newActivity);
                    System.out.println(score);
                }
            }
        });
        trueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedAnswer = 1;
                trueButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.light_orange))));
                falseButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
            }
        });
        falseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedAnswer = 2;
                falseButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.light_orange))));
                trueButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
            }
        });
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                trueButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                falseButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));

                if(questionID > questionList.size()-1){
                    Toast.makeText(EasyQuiz.this, R.string.quiz_finished,Toast.LENGTH_SHORT).show();
                    Intent newActivity = new Intent(EasyQuiz.this, ScoreActivity.class);
                    newActivity.putExtra("F_SCORE", score);
                    newActivity.putExtra("QUESTION_A", questionList.size());
                    startActivity(newActivity);
                }else{
                    if(selectedAnswer == -1){
                        Toast.makeText(EasyQuiz.this, R.string.please_pick_an_option,Toast.LENGTH_SHORT).show();
                    }else{
                        if(selectedAnswer == currentQuestion.getCorrectAnswer()){
                            Toast.makeText(EasyQuiz.this, R.string.correct_toast,Toast.LENGTH_SHORT).show();
                            score += 2;
                        }else if(savedShow){
                            Toast.makeText(EasyQuiz.this, "Nope, correct answer: " + questionList.get(questionID).getCorrectString(),Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(EasyQuiz.this, R.string.incorrect_toast,Toast.LENGTH_SHORT).show();
                        }
                        if(questionID == questionList.size()-1){
                            selectedAnswer = -1;
                            questionID++;
                            questionText.setText(R.string.no_more_questions);
                            trueButton.setVisibility(View.GONE);
                            falseButton.setVisibility(View.GONE);
                            submitButton.setText(R.string.finish);
                        }else{
                            selectedAnswer = -1;
                            questionID++;
                            currentQuestion = questionList.get(questionID);
                            questionText.setText(currentQuestion.getQuestion());
                        }
                    }
                }
            }
        });
    }
}