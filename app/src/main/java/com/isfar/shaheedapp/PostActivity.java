package com.isfar.shaheedapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PostActivity extends AppCompatActivity {

    CardView post_buttonCard;
    TextView tvPost;
    ProgressBar pbPost;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post);

        post_buttonCard = findViewById(R.id.post_buttonCard);
        tvPost = findViewById(R.id.tvPost);
        pbPost = findViewById(R.id.pbPost);


        // this is temporary code...
        post_buttonCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // I'll handle the Dynamics later...
                buttonActivated();
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        buttonFinished();
                        startActivity(new Intent(PostActivity.this, FeedActivity.class));
                    }
                },3000);

            }
        });



    }//===============


    private void buttonActivated(){
        pbPost.setVisibility(View.VISIBLE);
        tvPost.setVisibility(View.GONE);
    }

    private void buttonFinished(){
        pbPost.setVisibility(View.GONE);
        tvPost.setVisibility(View.VISIBLE);
        Toast.makeText(PostActivity.this, "Posted Successful", Toast.LENGTH_SHORT).show();
    }


}//==============================