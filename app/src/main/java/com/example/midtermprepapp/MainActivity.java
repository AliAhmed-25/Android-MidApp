package com.example.midtermprepapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends AppCompatActivity {

    // Array of all lecture classes to be launched
    private final Class<?>[] lectureActivities = new Class<?>[]{
            Lecture1Activity.class,
            Lecture2Activity.class,
            Lecture3Activity.class,
            Lecture4Activity.class,
            Lecture5Activity.class,
            Lecture6Activity.class,
            Lecture7Activity.class
    };

    // Array of lecture names for button text
    private final String[] lectureNames = new String[]{
            "Android Platform & Building Blocks",
            "Development Environment & Dependencies",
            "Android Studio Project Structure",
            "Default and Alternate Resources",
            "Layouts (Design and Usage)",
            "Input Controls & Events",
            "Activity Lifecycle & Intents"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout container = findViewById(R.id.lecture_list_container);

        for (int i = 0; i < lectureActivities.length; i++) {
            final int lectureNumber = i + 1;
            final Class<?> activityToLaunch = lectureActivities[i];
            final String lectureTitle = lectureNames[i];

            Button lectureButton = new Button(this);
            // Set button text, e.g., "Lecture 1: Android Platform & Building Blocks"
            lectureButton.setText(getString(R.string.lecture_title, lectureNumber, lectureTitle));

            // Set layout parameters for margin/padding for better look
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 8, 0, 8); // Add margin below each button
            lectureButton.setLayoutParams(params);

            // Set click listener
            lectureButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Start the corresponding lecture activity using an Explicit Intent
                    Intent intent = new Intent(MainActivity.this, activityToLaunch);
                    startActivity(intent);
                }
            });

            container.addView(lectureButton);
        }
    }
}
