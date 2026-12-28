package com.example.diceroller;

import android.os.Bundle;
import android.content.res.Configuration;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView diceImage;
    private Button rollButton;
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

        diceImage = findViewById(R.id.dice_image);
        rollButton = findViewById(R.id.roll_button);

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDice();
            }
        });
    }

    private void rollDice() {

        int number = random.nextInt(6) + 1;

        switch (number) {
            case 1:
                diceImage.setImageResource(R.drawable.dice_1);
                break;

            case 2:
                diceImage.setImageResource(R.drawable.dice_2);
                break;

            case 3:
                diceImage.setImageResource(R.drawable.dice_3);
                break;

            case 4:
                diceImage.setImageResource(R.drawable.dice_4);
                break;

            case 5:
                diceImage.setImageResource(R.drawable.dice_5);
                break;

            case 6:
                diceImage.setImageResource(R.drawable.dice_6);
                break;
        }
    }
}