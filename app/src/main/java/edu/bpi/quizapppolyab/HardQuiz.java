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

public class HardQuiz extends AppCompatActivity {

    TextView questionText;
    Button firstButton;
    Button secondButton;
    Button thirdButton;
    Button fourthButton;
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
        setContentView(R.layout.activity_hard_quiz);

        Intent activity = getIntent();

        SharedPreferences settingsFile = getSharedPreferences("prefs", MODE_PRIVATE);
        boolean savedShow = settingsFile.getBoolean("showKey", false);

        questionText = findViewById(R.id.question);
        firstButton = findViewById(R.id.button1);
        secondButton = findViewById(R.id.button2);
        thirdButton = findViewById(R.id.button3);
        fourthButton = findViewById(R.id.button4);
        submitButton = findViewById(R.id.submit);
        hintButton = findViewById(R.id.hint);
        score = 0;
        questionID = 0;
        selectedAnswer = -1;

        questionList = new ArrayList<>();
        questionList.add(new Question(getString(R.string.hard_question1),3,"3", getString(R.string.hard_hint1),getString(R.string.hard_question1_option1),getString(R.string.hard_question1_option2),getString(R.string.hard_question1_option3),getString(R.string.hard_question1_option4)));
        questionList.add(new Question(getString(R.string.hard_question2),4, "41-36", getString(R.string.hard_hint2),getString(R.string.hard_question2_option1),getString(R.string.hard_question2_option2),getString(R.string.hard_question2_option3),getString(R.string.hard_question2_option4)));
        questionList.add(new Question(getString(R.string.hard_question3),1,"Mr. Massey", getString(R.string.hard_hint3),getString(R.string.hard_question3_option1),getString(R.string.hard_question3_option2),getString(R.string.hard_question3_option3),getString(R.string.hard_question3_option4)));

        questionText.setText(questionList.get(0).getQuestion());
        firstButton.setText(questionList.get(0).getOption1());
        secondButton.setText(questionList.get(0).getOption2());
        thirdButton.setText(questionList.get(0).getOption3());
        fourthButton.setText(questionList.get(0).getOption4());
        currentQuestion = questionList.get(questionID);

        hintButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(questionID <= questionList.size()-1){
                    score -= 1;
                    Intent newActivity = new Intent(HardQuiz.this, ViewHintActivity.class);
                    newActivity.putExtra("HINT", currentQuestion.getHint());
                    startActivity(newActivity);
                }
                System.out.println(score);
            }
        });
        firstButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedAnswer = 1;
                firstButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.light_orange))));
                secondButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                thirdButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                fourthButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
            }
        });
        secondButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedAnswer = 2;
                secondButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.light_orange))));
                firstButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                thirdButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                fourthButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
            }
        });
        thirdButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedAnswer = 3;
                thirdButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.light_orange))));
                firstButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                secondButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                fourthButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
            }
        });
        fourthButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedAnswer = 4;
                fourthButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.light_orange))));
                firstButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                secondButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                thirdButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
            }
        });
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                firstButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                secondButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                thirdButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));
                fourthButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(getString(R.string.dark_orange))));

                if (questionID > questionList.size() - 1) {
                    Toast.makeText(HardQuiz.this, R.string.quiz_finished, Toast.LENGTH_SHORT).show();
                    Intent newActivity = new Intent(HardQuiz.this, ScoreActivity.class);
                    newActivity.putExtra("F_SCORE", score);
                    newActivity.putExtra("QUESTION_A", questionList.size());
                    startActivity(newActivity);
                } else {
                    if (selectedAnswer == -1) {
                        Toast.makeText(HardQuiz.this, R.string.please_pick_an_option, Toast.LENGTH_SHORT).show();
                    } else{
                        if (selectedAnswer == currentQuestion.getCorrectAnswer()) {
                            Toast.makeText(HardQuiz.this, R.string.correct_toast, Toast.LENGTH_SHORT).show();
                            score += 2;
                        } else if(savedShow){
                            Toast.makeText(HardQuiz.this, "Nope, correct Answer: " + questionList.get(questionID).getCorrectString(), Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(HardQuiz.this, R.string.incorrect_toast, Toast.LENGTH_SHORT).show();
                        }
                        if (questionID == questionList.size() - 1) {
                            selectedAnswer = -1;
                            questionID++;
                            questionText.setText(R.string.no_more_questions);
                            firstButton.setVisibility(View.GONE);
                            secondButton.setVisibility(View.GONE);
                            thirdButton.setVisibility(View.GONE);
                            fourthButton.setVisibility(View.GONE);
                            submitButton.setText(R.string.finish);
                        } else {
                            selectedAnswer = -1;
                            questionID++;
                            currentQuestion = questionList.get(questionID);
                            questionText.setText(currentQuestion.getQuestion());
                            firstButton.setText(currentQuestion.getOption1());
                            secondButton.setText(currentQuestion.getOption2());
                            thirdButton.setText(currentQuestion.getOption3());
                            fourthButton.setText(currentQuestion.getOption4());
                        }
                    }
                }
            }
        });
    }
}