package com.example.superheroesapp.network;

import com.example.superheroesapp.model.AuthResponse;
import com.example.superheroesapp.model.LoginRequest;
import com.example.superheroesapp.model.RegisterRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthApiService {
    @POST("api/auth/login")
    Call<AuthResponse> login(@Body LoginRequest request);

    @POST("api/auth/register")
    Call<AuthResponse> register(@Body RegisterRequest request);
}