package com.github.bibhassahu.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import org.jetbrains.annotations.Contract;

public class ResultActivity extends AppCompatActivity {
    TextView textViewFinalScore, textViewPerformance, textViewCorrectAnswer, textViewWrongAnswer;
    Button buttonRestartQuiz, buttonExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        textViewFinalScore = findViewById(R.id.textViewFinalScore);
        textViewPerformance = findViewById(R.id.textViewPerformance);
        textViewCorrectAnswer = findViewById(R.id.textViewCorrectAnswer);
        textViewWrongAnswer = findViewById(R.id.textViewWrongAnswer);
        buttonRestartQuiz = findViewById(R.id.buttonRestartQuiz);
        buttonExit = findViewById(R.id.buttonExit);

        Intent intent = getIntent();
        int score = intent.getIntExtra("score", 0);
        int correctAnswers = intent.getIntExtra("correctAnswers", 0);
        int wrongAnswers = intent.getIntExtra("wrongAnswers", 0);
        int totalQuestions = intent.getIntExtra("totalQuestions", 10);

        int percentage = (score * 100) / (totalQuestions * 10);

        textViewFinalScore.setText("Your Score: " + score + "/" + (totalQuestions * 10));
        textViewPerformance.setText(getPerformanceMessage(percentage));
        textViewCorrectAnswer.setText(String.valueOf(correctAnswers));
        textViewWrongAnswer.setText(String.valueOf(wrongAnswers));

        buttonRestartQuiz.setOnClickListener(v -> {
            Intent restartIntent = new Intent(ResultActivity.this, MainActivity.class);
            restartIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(restartIntent);
            finish();
        });

        buttonExit.setOnClickListener(v -> {
            finishAffinity();
        });
    }
    @NonNull
    @Contract(pure = true)
    private String getPerformanceMessage(int percentage) {
        if(percentage >= 90){
            return "Excellent!";
        } else if(percentage >= 70){
            return "Good Job!";
        } else if(percentage >= 50){
            return "Keep it up!";
        }
        return "Try Again!";
    }
}
