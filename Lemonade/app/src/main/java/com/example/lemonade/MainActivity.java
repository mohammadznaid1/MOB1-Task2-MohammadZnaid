package com.example.lemonade;

import android.os.Bundle;
import android.content.res.Configuration;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView lemonImage;
    private TextView instructionText;

    private int currentStep = 1;
    private int squeezeCount = 0;

    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        boolean isDarkMode =
                (getResources().getConfiguration().uiMode
                        & Configuration.UI_MODE_NIGHT_MASK)
                        == Configuration.UI_MODE_NIGHT_YES;

        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(
                        getWindow(), getWindow().getDecorView());

        controller.setAppearanceLightStatusBars(!isDarkMode);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);
                    return insets;
                });

        lemonImage = findViewById(R.id.lemon_image);
        instructionText = findViewById(R.id.instruction_text);

        lemonImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextStep();
            }
        });

        updateScreen();
    }

    private void nextStep() {

        switch (currentStep) {
            case 1:
                squeezeCount = random.nextInt(3) + 2;
                currentStep = 2;
                break;

            case 2:
                squeezeCount--;

                if (squeezeCount == 0) {
                    currentStep = 3;
                }
                break;

            case 3:
                currentStep = 4;
                break;

            case 4:
                currentStep = 1;
                break;
        }

        updateScreen();
    }

    private void updateScreen() {

        switch (currentStep) {
            case 1:
                lemonImage.setImageResource(R.drawable.lemon_tree);
                instructionText.setText(R.string.lemon_select);
                lemonImage.setContentDescription(
                        getString(R.string.lemon_tree_description));
                break;

            case 2:
                lemonImage.setImageResource(R.drawable.lemon_squeeze);
                instructionText.setText(R.string.lemon_squeeze);
                lemonImage.setContentDescription(
                        getString(R.string.lemon_squeeze_description));
                break;

            case 3:
                lemonImage.setImageResource(R.drawable.lemon_drink);
                instructionText.setText(R.string.lemon_drink);
                lemonImage.setContentDescription(
                        getString(R.string.lemon_drink_description));
                break;

            case 4:
                lemonImage.setImageResource(R.drawable.lemon_restart);
                instructionText.setText(R.string.lemon_restart);
                lemonImage.setContentDescription(
                        getString(R.string.lemon_restart_description));
                break;
        }
    }
}