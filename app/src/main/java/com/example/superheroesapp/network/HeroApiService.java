package com.example.superheroesapp.network;

import com.example.superheroesapp.model.Hero;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface HeroApiService {
    @GET("superhero-api/api/all.json")
    Call<List<Hero>> getAllHeroes();
}