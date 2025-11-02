package com.example.midtermprepapp;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public abstract class BaseLectureActivity extends AppCompatActivity {

    // Abstract method to be implemented by child classes to provide the correct array ID
    protected abstract int getLectureTopicsArrayId();
    protected abstract int getLectureNumber();
    protected abstract String getLectureName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Use the generic lecture display layout
        setContentView(R.layout.activity_lecture_display);

        // Set the toolbar title (based on the Manifest label, but we'll also set the content)
        TextView titleView = findViewById(R.id.lecture_title_text);
        String fullTitle = getString(R.string.lecture_title, getLectureNumber(), getLectureName());
        titleView.setText(fullTitle);
        setTitle(fullTitle); // Also set the Activity title

        // Find the container to dynamically add the topics
        LinearLayout topicsContainer = findViewById(R.id.topics_container);

        // Get the string array defined in strings.xml
        String[] topics = getResources().getStringArray(getLectureTopicsArrayId());

        // Dynamically create and add TextViews for each topic
        for (String topicData : topics) {
            // Topic data is stored as "TITLE|DESCRIPTION"
            String[] parts = topicData.split("\\|", 2);
            String title = parts[0];
            String description = parts.length > 1 ? parts[1] : "No description available.";

            // 1. Create Topic Title TextView
            TextView titleTextView = new TextView(this);
            titleTextView.setText("• " + title);
            titleTextView.setTextSize(18); // Larger text for main point
            titleTextView.setPadding(0, 16, 0, 4);
            titleTextView.setTextColor(ContextCompat.getColor(this, android.R.color.holo_blue_dark)); // Highlight titles
            titleTextView.setTypeface(null, android.graphics.Typeface.BOLD);
            topicsContainer.addView(titleTextView);

            // 2. Create Description TextView
            TextView descTextView = new TextView(this);
            descTextView.setText("    " + description); // Indent the description
            descTextView.setTextSize(15);
            descTextView.setPadding(0, 0, 0, 16);
            topicsContainer.addView(descTextView);
        }
    }
}
