
package com.example.sidequest;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.Manifest;
import android.content.pm.PackageManager;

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
    // Check if precise location permission is granted
    private void checkLocationPermission() {


        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)== PackageManager.PERMISSION_GRANTED){
            tvLocation.setText("premission granted");
        }
        else{
            String[] permissions = {
                    Manifest.permission.ACCESS_FINE_LOCATION,  Manifest.permission.ACCESS_COARSE_LOCATION
            };
            requestPermissions(permissions, 1);
        }

        }

        }
