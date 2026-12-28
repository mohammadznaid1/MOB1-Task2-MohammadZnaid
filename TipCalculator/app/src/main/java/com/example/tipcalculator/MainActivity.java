package com.example.tipcalculator;

import android.os.Bundle;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.materialswitch.MaterialSwitch;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText billAmount;
    private TextInputEditText tipPercentage;
    private MaterialSwitch roundUpSwitch;
    private TextView tipResult;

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
        controller.setAppearanceLightNavigationBars(!isDarkMode);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    Insets keyboard = insets.getInsets(
                            WindowInsetsCompat.Type.ime());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            Math.max(systemBars.bottom, keyboard.bottom)
                    );

                    return insets;
                });

        billAmount = findViewById(R.id.bill_amount);
        tipPercentage = findViewById(R.id.tip_percentage);
        roundUpSwitch = findViewById(R.id.round_up_switch);
        tipResult = findViewById(R.id.tip_result);

        TextWatcher textWatcher = new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start,
                                          int count,
                                          int after) {
            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start,
                                      int before,
                                      int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        billAmount.addTextChangedListener(textWatcher);
        tipPercentage.addTextChangedListener(textWatcher);

        roundUpSwitch.setOnCheckedChangeListener(
                (buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {

        String billText = billAmount.getText().toString().trim();
        String percentageText = tipPercentage.getText().toString().trim();

        if (billText.isEmpty() || percentageText.isEmpty()) {
            tipResult.setText(R.string.initial_tip);
            return;
        }

        try {

            double bill = Double.parseDouble(billText);
            double percentage = Double.parseDouble(percentageText);

            double tip = bill * percentage / 100;

            if (roundUpSwitch.isChecked()) {
                tip = Math.ceil(tip);
            }

            String formattedTip =
                    String.format(Locale.US, "$%.2f", tip);

            tipResult.setText(
                    getString(R.string.tip_amount, formattedTip));

        } catch (NumberFormatException e) {

            tipResult.setText(R.string.initial_tip);
        }
    }
}