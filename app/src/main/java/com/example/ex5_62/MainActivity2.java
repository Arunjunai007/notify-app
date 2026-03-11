package com.example.ex5_62;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView t;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        // Initialize TextView
        t = findViewById(R.id.textView3);

        // 🔹 Get message from Notification Intent
        String message = getIntent().getStringExtra("message");

        if (message != null) {
            t.setText(message);
        }
    }
}