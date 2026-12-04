package com.example.superheroesapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.superheroesapp.R;


import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.superheroesapp.HeroDetailActivity;
import com.example.superheroesapp.R;
import com.example.superheroesapp.adapter.HeroAdapter;
import com.example.superheroesapp.model.Hero;
import com.example.superheroesapp.network.HeroApiClient;
import com.example.superheroesapp.network.HeroApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {

    private EditText etSearchHero;
    private RecyclerView rvHeroes;
    private HeroAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        etSearchHero = view.findViewById(R.id.etSearchHero);
        rvHeroes = view.findViewById(R.id.rvHeroes);
        rvHeroes.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new HeroAdapter(new ArrayList<>(), hero -> {
            Intent intent = new Intent(requireContext(), HeroDetailActivity.class);
            intent.putExtra("hero_name", hero.getName());
            intent.putExtra("hero_fullname", hero.getFullName());
            intent.putExtra("hero_publisher", hero.getPublisher());
            intent.putExtra("hero_intelligence", hero.getIntelligence());
            intent.putExtra("hero_strength", hero.getStrength());
            intent.putExtra("hero_speed", hero.getSpeed());
            intent.putExtra("hero_image", hero.getImageUrl());
            startActivity(intent);
        });

        rvHeroes.setAdapter(adapter);

        etSearchHero.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        loadHeroes();

        return view;
    }

    private void loadHeroes() {
        HeroApiService apiService = HeroApiClient.getClient().create(HeroApiService.class);
        apiService.getAllHeroes().enqueue(new Callback<List<Hero>>() {
            @Override
            public void onResponse(Call<List<Hero>> call, Response<List<Hero>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setHeroes(response.body());
                } else {
                    Toast.makeText(requireContext(), "No se pudieron cargar los superhéroes", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Hero>> call, Throwable t) {
                Toast.makeText(requireContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}