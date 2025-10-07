package com.isfar.shaheedapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;


public class LoginTabFragment extends Fragment {

    CardView login_buttonCard;
    TextView tvLogin;
    ProgressBar pbLogin;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_login_tab, container, false);

        login_buttonCard = view.findViewById(R.id.login_buttonCard);
        tvLogin = view.findViewById(R.id.tvLogin);
        pbLogin = view.findViewById(R.id.pbLogin);

        login_buttonCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                //I'll handle the Dynamics Authentication later...

                // this is temporary code...
                buttonActivated();
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        buttonFinished();
                        startActivity(new Intent(getActivity(), ProfileActivity.class));
                    }
                },3000);

            }
        });


        return view;

    }//onCreate end.......


    // this is temporary code...
    private void buttonActivated(){
        pbLogin.setVisibility(View.VISIBLE);
        tvLogin.setVisibility(View.GONE);
    }

    private void buttonFinished(){
        pbLogin.setVisibility(View.GONE);
        tvLogin.setVisibility(View.VISIBLE);
        Toast.makeText(getActivity(), "Login Successful", Toast.LENGTH_SHORT).show();
    }


}//=============