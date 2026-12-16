
package com.example.sidequest;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LocationActivity extends AppCompatActivity {

    // Declare the screen components
    private TextView tvLocation;
    private Button btnLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Load the XML layout
        setContentView(R.layout.activity_location);

        // Connect the variables to the XML components
        tvLocation = findViewById(R.id.tvLocation);
        btnLocation = findViewById(R.id.btnLocation);

        // Set the button click listener
        btnLocation.setOnClickListener(v -> {

            // Display a message to test the button
            tvLocation.setText("Button is clicked");

        });
    }
}
