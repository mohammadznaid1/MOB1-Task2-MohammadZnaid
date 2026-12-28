package com.example.courseslist;

import android.os.Bundle;
import android.content.res.Configuration;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<Course> courses;
    private CourseAdapter adapter;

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

        courses = new ArrayList<>();

        courses.add(new Course(
                R.drawable.architecture, R.string.architecture, 58));

        courses.add(new Course(
                R.drawable.automotive, R.string.automotive, 30));

        courses.add(new Course(
                R.drawable.biology, R.string.biology, 90));

        courses.add(new Course(
                R.drawable.crafts, R.string.crafts, 121));

        courses.add(new Course(
                R.drawable.business, R.string.business, 78));

        courses.add(new Course(
                R.drawable.culinary, R.string.culinary, 118));

        courses.add(new Course(
                R.drawable.design, R.string.design, 423));

        courses.add(new Course(
                R.drawable.ecology, R.string.ecology, 28));

        courses.add(new Course(
                R.drawable.engineering, R.string.engineering, 67));

        courses.add(new Course(
                R.drawable.fashion, R.string.fashion, 92));

        courses.add(new Course(
                R.drawable.finance, R.string.finance, 100));

        courses.add(new Course(
                R.drawable.film, R.string.film, 165));

        courses.add(new Course(
                R.drawable.gaming, R.string.gaming, 37));

        courses.add(new Course(
                R.drawable.geology, R.string.geology, 290));

        recyclerView.setLayoutManager(
                new GridLayoutManager(this, 2));

        adapter = new CourseAdapter(courses);

        recyclerView.setAdapter(adapter);
    }
}