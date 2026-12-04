package com.example.superheroesapp.model;

public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private String birthdate;

    public RegisterRequest(String name, String email, String password, String birthdate) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.birthdate = birthdate;
    }
}