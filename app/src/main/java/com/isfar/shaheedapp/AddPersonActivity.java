package com.isfar.shaheedapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddPersonActivity extends AppCompatActivity {

    Button info_button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_person);

        info_button = findViewById(R.id.info_button);

        info_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //I'll handle the Dynamics later...

                // this is temporary code...
                startActivity(new Intent(AddPersonActivity.this, MainActivity.class));
                Toast.makeText(AddPersonActivity.this, "updated successfully", Toast.LENGTH_SHORT).show();

            }
        });

    }
}