package com.example.superheroesapp.model;

import com.google.gson.annotations.SerializedName;

public class Hero {
    private int id;
    private String name;

    @SerializedName("biography")
    private Biography biography;

    @SerializedName("powerstats")
    private Powerstats powerstats;

    @SerializedName("images")
    private HeroImage images;

    public int getId() {
        return id;
    }

    public String getName() {
        return name != null ? name : "Sin nombre";
    }

    public String getFullName() {
        if (biography != null && biography.fullName != null && !biography.fullName.isEmpty()) {
            return biography.fullName;
        }
        return "Desconocido";
    }

    public String getPublisher() {
        if (biography != null && biography.publisher != null && !biography.publisher.isEmpty()) {
            return biography.publisher;
        }
        return "Sin editorial";
    }

    public int getIntelligence() {
        return powerstats != null ? powerstats.intelligence : 0;
    }

    public int getStrength() {
        return powerstats != null ? powerstats.strength : 0;
    }

    public int getSpeed() {
        return powerstats != null ? powerstats.speed : 0;
    }

    public String getImageUrl() {
        if (images != null && images.md != null && !images.md.isEmpty()) {
            return images.md;
        }
        if (images != null && images.sm != null && !images.sm.isEmpty()) {
            return images.sm;
        }
        return "";
    }

    public static class Biography {
        private String fullName;
        private String publisher;
    }

    public static class Powerstats {
        private int intelligence;
        private int strength;
        private int speed;
    }

    public static class HeroImage {
        private String sm;
        private String md;
    }
}