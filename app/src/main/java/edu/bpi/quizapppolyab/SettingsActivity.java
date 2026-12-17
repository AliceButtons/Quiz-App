package edu.bpi.quizapppolyab;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

public class SettingsActivity extends AppCompatActivity {

    private SharedPreferences settingsFile;
    private static final String PREF_FILE = "prefs";
    private static final String NAME_KEY = "nameKey";
    private static final String SHOW_KEY = "showKey";
    EditText playerName;
    CheckBox showAnswer;
    Button saveButton;
    Button homeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);

        Intent activity = getIntent();

        playerName = findViewById(R.id.name);
        showAnswer = findViewById(R.id.checkbox);
        saveButton = findViewById(R.id.save);
        homeButton = findViewById(R.id.home);

        settingsFile = getSharedPreferences(PREF_FILE, MODE_PRIVATE);
        String savedName = settingsFile.getString(NAME_KEY, "");
        boolean savedShow = settingsFile.getBoolean(SHOW_KEY, false);

        playerName.setText(savedName);
        showAnswer.setChecked(savedShow);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = settingsFile.edit();
                editor.putString(NAME_KEY,playerName.getText().toString());
                editor.putBoolean(SHOW_KEY,showAnswer.isChecked());
                editor.apply();
            }
        });

        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}