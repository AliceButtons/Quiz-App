package edu.bpi.quizapppolyab;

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

    TextView questionText;
    Button trueButton;
    Button falseButton;
    Button submitButton;
    int score;
    int questionID;
    int selectedAnswer;
    List<Question> questionList;
    Question currentQuestion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        questionText = findViewById(R.id.question);
        trueButton = findViewById(R.id.button1);
        falseButton = findViewById(R.id.button2);
        submitButton = findViewById(R.id.submit);
        score = 0;
        questionID = 0;
        selectedAnswer = -1;

        questionList = new ArrayList<>();
        questionList.add(new Question("Poly is the #1 highschool in Baltimore City.",1));
        questionList.add(new Question("Poly was founded in 1884.",2));
        questionList.add(new Question("Poly has 7 pathways.",1));
        questionList.add(new Question("Poly has been at three different locations.",1));
        questionList.add(new Question("Poly was the first high school in baltimore to become co-ed.",2));

        questionText.setText(questionList.get(0).getQuestion());


        trueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               selectedAnswer = 1;
            }
        });
        falseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedAnswer = 2;

            }
        });
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(questionID == questionList.size()-1){
                    questionID++;
                    questionText.setText("No more questions");
                    submitButton.setText("Finish");

                }else if(questionID > questionList.size()-1){
                    Toast.makeText(MainActivity.this,"Quiz finished",Toast.LENGTH_SHORT).show();
                    Intent newActivity = new Intent(MainActivity.this, ScoreActivity.class);
                    newActivity.putExtra("F_SCORE", score);
                    newActivity.putExtra("QUESTION_A", questionList.size());
                    startActivity(newActivity);

                }else{
                    currentQuestion = questionList.get(questionID);
                    if(selectedAnswer == -1){
                        Toast.makeText(MainActivity.this,"Please pick an option.",Toast.LENGTH_SHORT).show();
                    }else if(selectedAnswer == currentQuestion.getCorrectAnswer()){
                        Toast.makeText(MainActivity.this,"Correct!",Toast.LENGTH_SHORT).show();
                        score ++;
                    }else{
                        Toast.makeText(MainActivity.this,"WRONG booooo",Toast.LENGTH_SHORT).show();
                    }
                    selectedAnswer = -1;
                    questionID++;
                    currentQuestion = questionList.get(questionID);
                    questionText.setText(currentQuestion.getQuestion());
                }

            }
        });


    }
}