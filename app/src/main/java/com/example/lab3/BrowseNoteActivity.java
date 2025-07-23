package com.example.lab3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BrowseNoteActivity extends AppCompatActivity {

    EditText searchInput;
    Button searchButton;
    ProgressBar searchProgressBar;
    TextView searchResultTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_browse_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        searchInput = findViewById(R.id.searchInput);
        searchButton = findViewById(R.id.searchButton);
        searchProgressBar = findViewById(R.id.searchProgressBar);
        searchResultTextView = findViewById(R.id.searchResultTextView);

        searchProgressBar.setVisibility(View.GONE);
        searchResultTextView.setVisibility(View.GONE);

        // Event Listener สำหรับปุ่มค้นหาที่ใช้ Multitasking
        searchButton.setOnClickListener(v -> {
            searchProgressBar.setVisibility(View.VISIBLE);
            searchResultTextView.setVisibility(View.GONE);

            new Thread(() -> {
                try {
                    Thread.sleep(2000); // Simulate a delay for data search
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Update UI on the main thread
                new Handler(Looper.getMainLooper()).post(() -> {
                    searchProgressBar.setVisibility(View.GONE);
                    searchResultTextView.setText("ไม่พบข้อมูล");
                    searchResultTextView.setVisibility(View.VISIBLE);
                });
            }).start();
        });
    }
}