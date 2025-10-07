package com.isfar.shaheedapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.squareup.picasso.Picasso;

public class DetailsActivity extends AppCompatActivity {

    ImageView shohidImgD;
    TextView shohidNameD, shohidDescD;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        shohidImgD = findViewById(R.id.shohidImgD);
        shohidNameD = findViewById(R.id.shohidNameD);
        shohidDescD = findViewById(R.id.shohidDescD);


        Bundle bundle = getIntent().getExtras();
        if (bundle != null){
            String url = bundle.getString("Image");
            Picasso.get().load(url).placeholder(R.drawable.default1).into(shohidImgD);
            shohidNameD.setText(bundle.getString("Title"));
            shohidDescD.setText(bundle.getString("Desc"));
        }


    }
}