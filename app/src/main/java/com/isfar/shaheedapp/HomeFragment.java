package com.isfar.shaheedapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    ImageSlider imageSlider;
    TextView tvShohidList;
    CardView HistoryCard, JulyCard, AllShohidCard, FeedCard, FreeCard, EnemyCard;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View myView = inflater.inflate(R.layout.fragment_home, container, false);

        //=========================================================
        imageSlider = myView.findViewById(R.id.imageSlider);
        tvShohidList = myView.findViewById(R.id.tvShohidList);
        HistoryCard = myView.findViewById(R.id.HistoryCard);
        JulyCard = myView.findViewById(R.id.JulyCard);
        AllShohidCard = myView.findViewById(R.id.AllShohidCard);
        FeedCard = myView.findViewById(R.id.FeedCard);
        FreeCard = myView.findViewById(R.id.FreeCard);
        EnemyCard = myView.findViewById(R.id.EnemyCard);
        //=========================================================

        //========= IMAGE ADD IN SLIDER =============================
        ArrayList<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(R.drawable.kota_andolon1, "এক নজরে আন্দোলন", ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.kota_andolon2, ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.kota_andolon3, ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.kota_andolon4, ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.kota_andolon5, ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.kota_andolon6, ScaleTypes.FIT));
        imageSlider.setImageList(slideModels, ScaleTypes.FIT);
        //========= IMAGE ADD IN SLIDER =============================


        tvShohidList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), ShohidListActivity.class));
            }
        });



    //================== GRID ONCLICK ================================================
        HistoryCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), HistoryActivity.class));
            }
        });

        JulyCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), JulyActivity.class));
            }
        });

        AllShohidCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), ShohidListActivity.class));
            }
        });

        FeedCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), FeedActivity.class));
            }
        });

        FreeCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), ShadinActivity.class));
            }
        });

        EnemyCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), EnemyActivity.class));
            }
        });
    //================== GRID ONCLICK ================================================








        return myView;

    }
}