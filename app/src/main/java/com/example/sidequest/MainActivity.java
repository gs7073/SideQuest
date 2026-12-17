package com.example.sidequest;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    private Button btnOpenLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnOpenLocation = findViewById(R.id.btnOpenLocation);

        btnOpenLocation.setOnClickListener(v -> {

            Intent activity1Intent = new Intent(MainActivity.this, LocationActivity.class);
            startActivity(activity1Intent);

        });

        };
    }