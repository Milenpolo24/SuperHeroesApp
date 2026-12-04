package com.example.superheroesapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

public class HeroDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hero_detail);

        ImageView ivImage = findViewById(R.id.ivDetailImage);
        TextView tvName = findViewById(R.id.tvDetailName);
        TextView tvFullName = findViewById(R.id.tvDetailFullName);
        TextView tvPublisher = findViewById(R.id.tvDetailPublisher);
        TextView tvStats = findViewById(R.id.tvDetailStats);

        String name = getIntent().getStringExtra("hero_name");
        String fullName = getIntent().getStringExtra("hero_fullname");
        String publisher = getIntent().getStringExtra("hero_publisher");
        int intelligence = getIntent().getIntExtra("hero_intelligence", 0);
        int strength = getIntent().getIntExtra("hero_strength", 0);
        int speed = getIntent().getIntExtra("hero_speed", 0);
        String imageUrl = getIntent().getStringExtra("hero_image");

        tvName.setText(name != null ? name : "Superhéroe");
        tvFullName.setText("Nombre real: " + (fullName != null ? fullName : "Desconocido"));
        tvPublisher.setText("Editorial: " + (publisher != null ? publisher : "Sin editorial"));
        tvStats.setText("Inteligencia: " + intelligence
                + "\nFuerza: " + strength
                + "\nVelocidad: " + speed);

        if (imageUrl != null && !imageUrl.isEmpty()) {
            Picasso.get()
                    .load(imageUrl)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .into(ivImage);
        }
    }
}