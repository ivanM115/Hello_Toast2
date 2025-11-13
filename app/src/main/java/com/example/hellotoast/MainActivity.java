package com.example.hellotoast;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int mCount = 0;
    private TextView mShowCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mShowCount = findViewById(R.id.text_count);

        Button toastButton = findViewById(R.id.button_toast);
        toastButton.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Hello Toast!", Toast.LENGTH_SHORT).show()
        );

        Button countButton = findViewById(R.id.button_count);
        countButton.setOnClickListener(v -> {
            mCount++;
            mShowCount.setText(String.valueOf(mCount));
        });
    }
}
