package com.isfar.shaheedapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;


public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        //I'll handle the Dynamics later...

    }

    @Override
    public void onBackPressed() {

        startActivity(new Intent(ProfileActivity.this, MainActivity.class));
        super.onBackPressed();
    }
}