package com.example.s72576_soalan2;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Tag
    private static final String TAG = "MainActivityLifecycle";

    // Store the counter
    private static final String KEY_COUNTER = "counter";

    // The counter variable
    private int counter = 0;

    // UI Component
    private TextView textViewCounter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate() called");

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        textViewCounter = findViewById(R.id.textViewCounter);

        if (savedInstanceState != null) {
            // Case: Activity is being recreated
            int savedCounter = savedInstanceState.getInt(KEY_COUNTER, 0);
            counter = savedCounter + 1;
            Log.d(TAG, "Activity recreated. Incrementing counter from " + savedCounter + " to " + counter);
        } else {
            // Case: Activity is launched for the first time
            counter = 0;
            Log.d(TAG, "Activity started for the first time. Counter initialized to " + counter);
        }

        textViewCounter.setText(String.valueOf(counter));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart() called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume() called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause() called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy() called");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d(TAG, "onSaveInstanceState() called - Saving counter: " + counter);

        outState.putInt(KEY_COUNTER, counter);
    }
}