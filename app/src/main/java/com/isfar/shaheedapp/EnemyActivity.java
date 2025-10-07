package com.isfar.shaheedapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;

public class EnemyActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    HashMap<String,String> hashMap;
    ArrayList< HashMap<String,String> > arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enemy);

        recyclerView = findViewById(R.id.recyclerView);

        List();

        myAdapter myAdapter = new myAdapter();
        recyclerView.setLayoutManager(new GridLayoutManager(EnemyActivity.this,2));
        recyclerView.setAdapter(myAdapter);


    }

    private class myAdapter extends RecyclerView.Adapter<myAdapter.myViewHolder> {

        @NonNull
        @Override
        public myViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

            LayoutInflater layoutInflater = getLayoutInflater();
            View view1 = layoutInflater.inflate(R.layout.enemy, parent, false);

            return new myViewHolder(view1);
        }

        @Override
        public void onBindViewHolder(@NonNull myViewHolder holder, int position) {

            hashMap = arrayList.get(position);

            String url = hashMap.get("url");
            String name = hashMap.get("name");

            Picasso.get().load(url).placeholder(R.drawable.dog).into(holder.imageView);

            holder.textView.setText(name);

        }

        @Override
        public int getItemCount() {
            return arrayList.size();
        }

        private class myViewHolder extends RecyclerView.ViewHolder {

            ImageView imageView;
            TextView textView;
            public myViewHolder(@NonNull View itemView) {
                super(itemView);

                imageView = itemView.findViewById(R.id.enemyImg);
                textView = itemView.findViewById(R.id.enemyName);

            }
        }

    }

    //============================================================
    private void List(){

        arrayList = new ArrayList<>();

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/%E0%A6%AE%E0%A7%87%E0%A6%B9%E0%A7%87%E0%A6%A6%E0%A7%80-%E0%A6%B9%E0%A6%BE%E0%A6%B8%E0%A6%BE%E0%A6%A8-%E0%A6%95%E0%A6%BE%E0%A6%89%E0%A6%B8%E0%A6%BE%E0%A6%B0_01.jpg");
        hashMap.put("name", "Mehedi Hasan Sajeeb");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/453416957_1029233582094707_4124007712039784583_n-1.jpg");
        hashMap.put("name", "Redowanul Islam");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/rakib-hassan-ratul_05.jpeg");
        hashMap.put("name", "MD Rakib Hassan");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/Junayet-Al-Habib_06.webp");
        hashMap.put("name", "Junayet Al Habib");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/452276952_1210306950119541_381565650964526671_n.jpg");
        hashMap.put("name", "Sakib Arafat Mridha");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/Yunus-Ali_08.jpg");
        hashMap.put("name", "Yunus Ali");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/Byazid_09.jpeg");
        hashMap.put("name", "Byazid");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/MD-Arshad-Hossain-Akash_2unverified-1.jpg");
        hashMap.put("name", "MD Arshad Hossain");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/Abdullah-Kaiyum_11.jpg");
        hashMap.put("name", "Abdullah Kaiyum");
        hashMap.put("title", "");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("url", "https://chinerakhun.com/wp-content/uploads/2024/08/Ashraful-Hasan-Mohon_22.jpg");
        hashMap.put("name", "Ashraful Hasan");
        hashMap.put("title", "");
        arrayList.add(hashMap);


    }
    //=============================================================

}