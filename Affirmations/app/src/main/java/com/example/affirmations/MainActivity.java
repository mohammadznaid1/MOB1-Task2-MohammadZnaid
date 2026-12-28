package com.example.affirmations;

import android.os.Bundle;
import android.content.res.Configuration;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<Affirmation> affirmations;
    private AffirmationAdapter adapter;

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

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        recyclerView = findViewById(R.id.recycler_view);

        affirmations = new ArrayList<>();

        affirmations.add(new Affirmation(
                R.drawable.image1, R.string.affirmation1));

        affirmations.add(new Affirmation(
                R.drawable.image2, R.string.affirmation2));

        affirmations.add(new Affirmation(
                R.drawable.image3, R.string.affirmation3));

        affirmations.add(new Affirmation(
                R.drawable.image4, R.string.affirmation4));

        affirmations.add(new Affirmation(
                R.drawable.image5, R.string.affirmation5));

        affirmations.add(new Affirmation(
                R.drawable.image6, R.string.affirmation6));

        affirmations.add(new Affirmation(
                R.drawable.image7, R.string.affirmation7));

        affirmations.add(new Affirmation(
                R.drawable.image8, R.string.affirmation8));

        affirmations.add(new Affirmation(
                R.drawable.image9, R.string.affirmation9));

        affirmations.add(new Affirmation(
                R.drawable.image10, R.string.affirmation10));

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        adapter = new AffirmationAdapter(affirmations);

        recyclerView.setAdapter(adapter);
    }
}