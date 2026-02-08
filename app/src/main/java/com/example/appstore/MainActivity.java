package com.example.appstore;


import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        RecyclerView categoryRecycler = findViewById(R.id.rvB_categories);
        categoryRecycler.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        ArrayList<Category> categories = new ArrayList<>();
        categories.add(new Category("Top free"));
        categories.add(new Category("Categories"));
        categories.add(new Category("New"));


        categoryRecycler.setAdapter(new CategoryAdapter(this, categories));


        RecyclerView mainRecycler = findViewById(R.id.rvB_items);
        mainRecycler.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<Item> items = new ArrayList<>();
        items.add(new Item(2, "Vita Mahjong", "Board · Puzzle", "4.6 ★ · 142 MB",R.drawable.ic_block_blastt));
        items.add(new Item(1, "Block Blast!", "Puzzle · Casual", "4.5 ★ · 161 MB",R.drawable.ic_block_blast));
        items.add(new Item(5, "Vita Mahjong", "Board · Puzzle", "4.6 ★ · 142 MB",R.drawable.ic_block_blasttty));
        items.add(new Item(6, "Candy Quest", "Arcade · Fun", "4.4 ★ · 98 MB",R.drawable.ic_block_blast));
        items.add(new Item(7, "Block Blast!", "Puzzle · Casual", "4.5 ★ · 161 MB",R.drawable.ic_block_blastttt));

        mainRecycler.setAdapter(new ItemsAdapter(this, items));
    }
}