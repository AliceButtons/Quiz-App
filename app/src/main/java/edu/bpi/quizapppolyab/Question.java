package edu.bpi.quizapppolyab;

public class Question {
    String question;
    int correctAnswer;
    String correctString;
    String hint;
    String option1;
    String option2;
    String option3;
    String option4;

    public Question(String question, int correctAnswer, String correctString, String hint){
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.correctString = correctString;
        this.hint = hint;
    }
    public Question(String question, int correctAnswer, String correctString, String hint, String option1, String option2, String option3, String option4){
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.correctString = correctString;
        this.hint = hint;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
    }

    public String getQuestion(){
        return question;
    }
    public int getCorrectAnswer(){
        return correctAnswer;
    }
    public String getCorrectString(){return correctString;}
    public String getHint(){
        return hint;
    }
    public String getOption1(){
        return option1;
    }
    public String getOption2(){
        return option2;
    }
    public String getOption3(){
        return option3;
    }
    public String getOption4(){
        return option4;
    }

}
