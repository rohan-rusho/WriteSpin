package com.infinityalgostation.niketonbdadmin;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText inputDifficulty;
    private AppCompatButton btnSpin, btnCopyChallenge, btnShareChallenge, btnResetChallenge;
    private CardView resultCardWriteSpin;
    private TextView textChallengeResult;
    private String currentChallenge = "";

    private final Random random = new Random();
    private final Map<String, List<String>> challengesByDifficulty = new HashMap<>();
    private final List<String> defaultChallenges = Arrays.asList(
            "Write a story including an elevator, a secret, and a rainstorm.",
            "Describe an argument from the point of view of a child’s toy.",
            "Write a dialogue using only questions."
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputDifficulty = findViewById(R.id.inputDifficulty);
        btnSpin = findViewById(R.id.btnSpin);
        btnCopyChallenge = findViewById(R.id.btnCopyChallenge);
        btnShareChallenge = findViewById(R.id.btnShareChallenge);
        btnResetChallenge = findViewById(R.id.btnResetChallenge);
        resultCardWriteSpin = findViewById(R.id.resultCardWriteSpin);
        textChallengeResult = findViewById(R.id.textChallengeResult);

        initChallenges();

        btnSpin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                generateChallenge();
            }
        });

        btnCopyChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                copyChallenge();
            }
        });

        btnShareChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                shareChallenge();
            }
        });

        btnResetChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetAll();
            }
        });
    }

    private void initChallenges() {
        challengesByDifficulty.put("easy", Arrays.asList(
                "Write a paragraph that describes your favorite place using all five senses.",
                "Start a story with the sentence: 'Today was no ordinary day.'",
                "Write three sentences where each starts with the word 'Suddenly.'"
        ));
        challengesByDifficulty.put("medium", Arrays.asList(
                "Describe a scene where two characters argue but neither speaks a word.",
                "Write a story in which the weather is a main character.",
                "Write 150 words without using the letter 'e'."
        ));
        challengesByDifficulty.put("hard", Arrays.asList(
                "Write a short story backwards—from the ending to the beginning.",
                "Write an emotional scene without using the words 'sad,' 'cry,' 'angry,' or 'happy.'",
                "Describe a world where time runs backwards, in under 200 words."
        ));
    }

    private void generateChallenge() {
        String difficultyInput = inputDifficulty.getText().toString().trim().toLowerCase(Locale.ROOT);
        if (TextUtils.isEmpty(difficultyInput)) {
            Toast.makeText(this, "Please enter difficulty!", Toast.LENGTH_SHORT).show();
            return;
        }

        String key = difficultyInput;
        if (key.contains("easy")) {
            key = "easy";
        } else if (key.contains("med")) {
            key = "medium";
        } else if (key.contains("hard")) {
            key = "hard";
        }

        List<String> pool = challengesByDifficulty.get(key);
        if (pool == null || pool.isEmpty()) {
            pool = defaultChallenges;
        }

        currentChallenge = pool.get(random.nextInt(pool.size()));
        textChallengeResult.setText(currentChallenge);
        resultCardWriteSpin.setVisibility(View.VISIBLE);
    }

    private void copyChallenge() {
        if (TextUtils.isEmpty(currentChallenge)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("WriteSpin Challenge", currentChallenge);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareChallenge() {
        if (TextUtils.isEmpty(currentChallenge)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, currentChallenge + " (via WriteSpin!)");
        startActivity(Intent.createChooser(shareIntent, "Share WriteSpin Challenge"));
    }

    private void resetAll() {
        inputDifficulty.setText("");
        currentChallenge = "";
        textChallengeResult.setText("Challenge will appear here");
        resultCardWriteSpin.setVisibility(View.GONE);
    }
}