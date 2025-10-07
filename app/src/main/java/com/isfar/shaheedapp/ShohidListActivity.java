package com.isfar.shaheedapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ShohidListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<DataClass> dataList;
    MyAdapter adapter;
    DataClass androidData;
    SearchView searchView;
    CardView addPerson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shohid_list);

        recyclerView = findViewById(R.id.recyclerView);
        searchView = findViewById(R.id.search);
        addPerson = findViewById(R.id.addPerson);

//=======================================================================
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }
            @Override
            public boolean onQueryTextChange(String newText) {
                searchList(newText);
                return true;
            }
        });
//=======================================================================

        shohidList();

        GridLayoutManager gridLayoutManager = new GridLayoutManager(ShohidListActivity.this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);
        adapter = new MyAdapter(ShohidListActivity.this, dataList);
        recyclerView.setAdapter(adapter);


        addPerson.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ShohidListActivity.this, AddPersonActivity.class));
            }
        });


    }//ON CREATE END HARE........

//================================================================================
    private void searchList(String text){
        List<DataClass> dataSearchList = new ArrayList<>();
        for (DataClass data : dataList){
            if (data.getDataTitle().toLowerCase().contains(text.toLowerCase())) {
                dataSearchList.add(data);
            }
        }
        if (dataSearchList.isEmpty()){
            Toast.makeText(this, "Not Found", Toast.LENGTH_SHORT).show();
        } else {
            adapter.setSearchList(dataSearchList);
        }
    }
//================================================================================

//======================= PRIVATE METHOD OF LIST ==============================================

    private void shohidList() {

        dataList = new ArrayList<>();
        androidData = new DataClass("আবু সাইদ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSA9NJSnHNqMBI28s8CXANaJl5dH5hZWHk2Lw&s","আবু সাঈদ (২০০১ - ১৬ জুলাই ২০২৪) ছিলেন একজন বাংলাদেশী শিক্ষার্থী ও ২০২৪ সালের কোটা সংস্কার আন্দোলনের সক্রিয়কর্মী। তিনি এই আন্দোলনের রংপুর বেগম রোকেয়া বিশ্ববিদ্যালয়ের একজন সমন্বয়ক ছিলেন। ১৬ই জুলাই আন্দোলন চলাকালে একজন পুলিশ সদস্যের গুলিতে তিনি মৃত্যুবরণ করেন। কোটা আন্দোলনকারীরা তাকে আন্দোলনের প্রথম শহিদ বলে আখ্যায়িত করে।\n\n১৬ই জুলাই দুপুর আড়াইটা থেকে তিনটার দিকে রোকেয়া বিশ্ববিদ্যালয়ের সামনে কোটা সংস্কার শিক্ষার্থী ও পুলিশের সংঘর্ষ হয়। এই ছাত্রদের ছত্রভঙ্গ করার জন্য টিয়ার গ্যাস নিক্ষেপ ও লাঠিচার্জ করে। ছাত্রদের সবাই স্থান ত্যাগ করলেও আবু সাঈদ স্থান ত্যাগ করেনি। সে হাতে একটি লাঠি নিয়ে দাঁড়িয়ে ছিলো। পুলিশ এই অবস্থায় তার উপরে গুলি ছুড়ে। সংঘর্ষ শুরু হলে আন্দোলনকারীদের মধ্যে সবার আগে ছিলেন আবু সাঈদ। অন্যরা একটু পেছনে ছিলেন। আবু সাঈদের ঠিক সামনে অবস্থান ছিল পুলিশের। পুলিশের অবস্থানের জায়গাটি ছিল বিশ্ববিদ্যালয়ের প্রধান ফটকের সামনে। উল্টো দিক থেকে রাবার বুলেট ছুড়ছিলেন পুলিশের সদস্যরা। তারপরও অবস্থান থেকে সরেননি আবু সাঈদ, দাঁড়িয়েই ছিলেন, তাঁর হাতে ছিল একটি লাঠি। তিনি সেই লাঠি দিয়ে রাবার বুলেট ঠেকানোর চেষ্টা করছিলেন। একপর্যায়ে শরীরে একের পর এক রাবার বুলেটে ক্ষতবিক্ষত হওয়ার পর মাটিতে লুটিয়ে পড়েন আবু সাঈদ। হাসপাতালে আনার আগেই তিনি মৃত্যুবরণ করেন।");
        dataList.add(androidData);
        androidData = new DataClass("মীর মুগ্ধ", "https://www.thedailystar.net/sites/default/files/images/2024/08/02/mughdo.jpg","শহীদ মীর মাহফুজুর রহমান মুগ্ধ ছিলেন একজন বাংলাদেশী শিক্ষার্থী এবং কোটা সংস্কার আন্দোলনের সক্রিয় কর্মী। তিনি একজন মুক্তপেশাজীবী বা ফ্রিল্যান্সার হিসেবেও কাজ করতেন। আন্দোলনের সময় খাবার পানি এবং বিস্কুট বিতরণ করতে গিয়ে গুলিবিদ্ধ হয়ে নিহত হন। মুগ্ধর মৃত্যু কোটা সংস্কার আন্দোলনের একটি গুরুত্বপূর্ণ ঘটনা হিসেবে স্মরণীয় হয়ে আছে। ‘‘ ভাই পানি লাগবে কারও, পানি ’’ - মুগ্ধের এ কথাটি এখনো সারা বাংলাদেশকে কাদাঁয়।\n\nমীর মাহফুজুর রহমান মুগ্ধ ১৮ জুলাই রাজধানীর উত্তরায় কোটা সংস্কারের আন্দোলনের পুলিশের হাতে গুলিবিদ্ধ হলে তার বন্ধু জাকিরুল ইসলাম তাকে ক্রিসেন্ট হাসপাতালে ইমার্জেন্সি ভাবে নিয়ে গেলে চিকিৎসা শেষে ডাক্তার রুম থেকে বের হয়ে তাকে মৃত ঘোষণা করেন।\nমুগ্ধর মৃত্যু কোটা সংস্কার আন্দোলনের একটি প্রতীকী ঘটনা হিসেবে বিবেচনা করা হয় এবং এটি আন্দোলনকারীদের মধ্যে একটি শক্তিশালী প্রতীক হয়ে উঠে।");
        dataList.add(androidData);
        androidData = new DataClass("ফয়সাল আহমেদ শান্ত", "https://www.tbsnews.net/sites/default/files/styles/infograph/public/images/2024/07/28/faisal-ahmed-shanto_0.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("মোঃ ওয়াসিম আকরুম", "https://ttb.news/wp-content/uploads/2024/08/%E0%A6%AE%E0%A7%8B%E0%A6%83-%E0%A6%93%E0%A6%AF%E0%A6%BC%E0%A6%BE%E0%A6%B8%E0%A6%BF%E0%A6%AE-%E0%A6%86%E0%A6%95%E0%A6%B0%E0%A7%81%E0%A6%AE.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("তাহমিদ তামিম", "https://www.risingbd.com/media/imgAll/2024July/tamim-2407280414.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("আশহাবুল ইয়ামিন", "https://www.dailynayadiganta.com/resources/img/article/202408/857507_144.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("জাহিদ্দুজ্জামান তানভিন", "https://banglaoutlook.org/uploads/2024/07/online/photos/tanvin-6699151a1cee4.jpeg","");
        dataList.add(androidData);
        androidData = new DataClass("জিল্লুর শেখ", "https://cdn.bdnews24.com/bdnews24/media/bangla/imgAll/2024July/gopalganj-quota-jillur-dead-280724-01-1722281721.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("শাকিল পারভেজ", "https://www.arthosuchak.com/wp-content/uploads/2024/07/parvej-shakil.png","");
        dataList.add(androidData);
        androidData = new DataClass("ফাহমিন জাফর", "https://cdn.ajkerpatrica.net/contents/cache/images/640x0x1/uploads/media/2024/08/02/690794bfe35bf50491d04d96d587875b-66acc81d615b9.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("রুদ্র সেন", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTm4VSb0yrFC_jovi_Le97pYQWOW3Gdw9gt-A&s","");
        dataList.add(androidData);
        androidData = new DataClass("হাসান মেহেদী", "https://bucket.barta24.com/uploads/news/2024/Jul/18/1721312313235.jpeg","");
        dataList.add(androidData);
        androidData = new DataClass("সাকিব হাসান", "https://shohid.info/shohid/sakib-hasan.jpg","");
        dataList.add(androidData);
    //===================================
        androidData = new DataClass("আবু সাইদ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSA9NJSnHNqMBI28s8CXANaJl5dH5hZWHk2Lw&s","");
        dataList.add(androidData);
        androidData = new DataClass("মীর মুগ্ধ", "https://www.thedailystar.net/sites/default/files/images/2024/08/02/mughdo.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("ফয়সাল আহমেদ শান্ত", "https://www.tbsnews.net/sites/default/files/styles/infograph/public/images/2024/07/28/faisal-ahmed-shanto_0.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("মোঃ ওয়াসিম আকরুম", "https://ttb.news/wp-content/uploads/2024/08/%E0%A6%AE%E0%A7%8B%E0%A6%83-%E0%A6%93%E0%A6%AF%E0%A6%BC%E0%A6%BE%E0%A6%B8%E0%A6%BF%E0%A6%AE-%E0%A6%86%E0%A6%95%E0%A6%B0%E0%A7%81%E0%A6%AE.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("তাহমিদ তামিম", "https://www.risingbd.com/media/imgAll/2024July/tamim-2407280414.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("আশহাবুল ইয়ামিন", "https://www.dailynayadiganta.com/resources/img/article/202408/857507_144.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("জাহিদ্দুজ্জামান তানভিন", "https://banglaoutlook.org/uploads/2024/07/online/photos/tanvin-6699151a1cee4.jpeg","");
        dataList.add(androidData);
        androidData = new DataClass("শাকিল পারভেজ", "https://www.arthosuchak.com/wp-content/uploads/2024/07/parvej-shakil.png","");
        dataList.add(androidData);
        androidData = new DataClass("ফাহমিন জাফর", "https://cdn.ajkerpatrica.net/contents/cache/images/640x0x1/uploads/media/2024/08/02/690794bfe35bf50491d04d96d587875b-66acc81d615b9.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("রুদ্র সেন", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTm4VSb0yrFC_jovi_Le97pYQWOW3Gdw9gt-A&s","");
        dataList.add(androidData);
        androidData = new DataClass("হাসান মেহেদী", "https://bucket.barta24.com/uploads/news/2024/Jul/18/1721312313235.jpeg","");
        dataList.add(androidData);
        androidData = new DataClass("সাকিব হাসান", "https://shohid.info/shohid/sakib-hasan.jpg","");
        dataList.add(androidData);
//===============================================
        androidData = new DataClass("আবু সাইদ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSA9NJSnHNqMBI28s8CXANaJl5dH5hZWHk2Lw&s","");
        dataList.add(androidData);
        androidData = new DataClass("মীর মুগ্ধ", "https://www.thedailystar.net/sites/default/files/images/2024/08/02/mughdo.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("ফয়সাল আহমেদ শান্ত", "https://www.tbsnews.net/sites/default/files/styles/infograph/public/images/2024/07/28/faisal-ahmed-shanto_0.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("মোঃ ওয়াসিম আকরুম", "https://ttb.news/wp-content/uploads/2024/08/%E0%A6%AE%E0%A7%8B%E0%A6%83-%E0%A6%93%E0%A6%AF%E0%A6%BC%E0%A6%BE%E0%A6%B8%E0%A6%BF%E0%A6%AE-%E0%A6%86%E0%A6%95%E0%A6%B0%E0%A7%81%E0%A6%AE.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("তাহমিদ তামিম", "https://www.risingbd.com/media/imgAll/2024July/tamim-2407280414.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("আশহাবুল ইয়ামিন", "https://www.dailynayadiganta.com/resources/img/article/202408/857507_144.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("জাহিদ্দুজ্জামান তানভিন", "https://banglaoutlook.org/uploads/2024/07/online/photos/tanvin-6699151a1cee4.jpeg","");
        dataList.add(androidData);
        androidData = new DataClass("শাকিল পারভেজ", "https://www.arthosuchak.com/wp-content/uploads/2024/07/parvej-shakil.png","");
        dataList.add(androidData);
        androidData = new DataClass("ফাহমিন জাফর", "https://cdn.ajkerpatrica.net/contents/cache/images/640x0x1/uploads/media/2024/08/02/690794bfe35bf50491d04d96d587875b-66acc81d615b9.jpg","");
        dataList.add(androidData);
        androidData = new DataClass("রুদ্র সেন", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTm4VSb0yrFC_jovi_Le97pYQWOW3Gdw9gt-A&s","");
        dataList.add(androidData);
        androidData = new DataClass("হাসান মেহেদী", "https://bucket.barta24.com/uploads/news/2024/Jul/18/1721312313235.jpeg","");
        dataList.add(androidData);
        androidData = new DataClass("সাকিব হাসান", "https://shohid.info/shohid/sakib-hasan.jpg","");
        dataList.add(androidData);



    }

//======================= PRIVATE METHOD OF LIST ==============================================


}//MAIN ACTIVITY END HARE.....