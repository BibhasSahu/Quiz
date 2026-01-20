package com.github.bibhassahu.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {
    TextView textViewProgress, textViewScore, textViewQuestion;
    RadioGroup radioGroupOptions;
    RadioButton radioButtonOption1, radioButtonOption2, radioButtonOption3, radioButtonOption4;
    Button buttonNext;

    private List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int correctAnswers = 0;
    private int wrongAnswers = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        textViewProgress = findViewById(R.id.textViewProgress);
        textViewScore = findViewById(R.id.textViewScore);
        textViewQuestion = findViewById(R.id.textViewQuestion);
        radioGroupOptions = findViewById(R.id.radioGroupOptions);
        radioButtonOption1 = findViewById(R.id.radioButtonOption1);
        radioButtonOption2 = findViewById(R.id.radioButtonOption2);
        radioButtonOption3 = findViewById(R.id.radioButtonOption3);
        radioButtonOption4 = findViewById(R.id.radioButtonOption4);
        buttonNext = findViewById(R.id.buttonNext);

        initializeQuestions();

        loadQuestion();

        radioGroupOptions.setOnCheckedChangeListener((group, checkedId) -> {
            buttonNext.setEnabled(true);
        });

        buttonNext.setOnClickListener(v -> {
            checkAnswer();
            currentQuestionIndex++;
            if (currentQuestionIndex < questionList.size()) {
                loadQuestion();
            } else {
                showResult();
            }
        });
    }

    public void initializeQuestions(){
        questionList = new ArrayList<>();

        questionList.add(new Question(
                "What was the original name of the Android operating system before it was acquired by Google?",
                new String[]{"RoboOS","Android Inc.","Blueberry","Alpha OS"},
                1
        ));

        questionList.add(new Question(
                "What sweet treat naming convention is used for public Android versions?",
                new String[]{"Ice Cream Flavors","Desserts","Candy Bars","Fruits"},
                1
        ));

        questionList.add(new Question(
                "Which Android version introduced the Material Design language?",
                new String[]{"Jelly Bean","KitKat","Lollipop","Marshmallow"},
                2
        ));

        questionList.add(new Question(
                "What is the name of Android's current runtime environment that replaced Dalvik?",
                new String[]{"JVM","ART","KVM","Node"},
                1
        ));

        questionList.add(new Question(
                "Which company manufactured the first commercial Android phone?",
                new String[]{"Samsung","Motorola","Sony Ericsson","HTC"},
                3
        ));

        questionList.add(new Question(
                "What file format is used for Android application packages?",
                new String[]{".exe",".ipa",".apk",".app"},
                2
        ));

        questionList.add(new Question(
                "Which Android version introduced runtime permissions (ask when needed)?",
                new String[]{"KitKat (4.4)","Lollipop (5.0)","Marshmallow (6.0)","Nougat (7.0)"},
                2
        ));

        questionList.add(new Question(
                "What was the internal codename for the Android 10 release?",
                new String[]{"Pie","Quince","Quiche","Q"},
                3
        ));

        questionList.add(new Question(
                "Which of these is NOT a component of the Android architecture?",
                new String[]{"Activities","Services","Broadcast Receivers","Widgets"},
                3
        ));

        questionList.add(new Question(
                "What does ADB stand for in Android development?",
                new String[]{"Android Data Bridge","Android Debug Bridge","App Development Bridge","Android Device Browser"},
                1
        ));
    }

    private void loadQuestion(){
        Question currentQuestion = questionList.get(currentQuestionIndex);

        textViewProgress.setText(currentQuestionIndex+1+"/"+questionList.size());
        textViewScore.setText("Score: "+score);
        textViewQuestion.setText(currentQuestion.getQuestionText());

        String[] options = currentQuestion.getOptions();
        radioButtonOption1.setText(options[0]);
        radioButtonOption2.setText(options[1]);
        radioButtonOption3.setText(options[2]);
        radioButtonOption4.setText(options[3]);

        radioGroupOptions.clearCheck();

        buttonNext.setEnabled(false);

        if(currentQuestionIndex == questionList.size() - 1){
            buttonNext.setText("Finish");
        } else {
            buttonNext.setText("Next Question");
        }
    }

    private void checkAnswer() {
        int selectedId = radioGroupOptions.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Please select a answer", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedIndex = -1;
        if (selectedId == radioButtonOption1.getId()) {
            selectedIndex = 0;
        } else if(selectedId == R.id.radioButtonOption2){
            selectedIndex = 1;
        } else if(selectedId == R.id.radioButtonOption3) {
            selectedIndex = 2;
        } else if(selectedId == R.id.radioButtonOption4) {
            selectedIndex = 3;
        }

        Question currentQuestion = questionList.get(currentQuestionIndex);

        if(currentQuestion.isCorrect(selectedIndex)){
            score += 10;
            correctAnswers++;
            Toast.makeText(this, "Correct! +10", Toast.LENGTH_SHORT).show();
        } else {
            wrongAnswers++;
            Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show();
        }
    }

    private void showResult(){
        Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
        intent.putExtra("score", score);
        intent.putExtra("correctAnswers", correctAnswers);
        intent.putExtra("wrongAnswers", wrongAnswers);
        intent.putExtra("totalQuestions", questionList.size());
        startActivity(intent);
        finish();
    }
}
