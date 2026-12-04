package com.example.superheroesapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.superheroesapp.R;
import com.example.superheroesapp.model.Hero;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HeroAdapter extends RecyclerView.Adapter<HeroAdapter.HeroViewHolder> {

    public interface OnHeroClickListener {
        void onHeroClick(Hero hero);
    }

    private final List<Hero> fullList;
    private final List<Hero> filteredList;
    private final OnHeroClickListener listener;

    public HeroAdapter(List<Hero> heroes, OnHeroClickListener listener) {
        this.fullList = new ArrayList<>(heroes);
        this.filteredList = new ArrayList<>(heroes);
        this.listener = listener;
    }

    public void setHeroes(List<Hero> heroes) {
        fullList.clear();
        fullList.addAll(heroes);

        filteredList.clear();
        filteredList.addAll(heroes);
        notifyDataSetChanged();
    }

    public void filter(String query) {
        filteredList.clear();
        if (query == null || query.trim().isEmpty()) {
            filteredList.addAll(fullList);
        } else {
            String text = query.toLowerCase(Locale.getDefault()).trim();
            for (Hero hero : fullList) {
                if (hero.getName().toLowerCase(Locale.getDefault()).contains(text)) {
                    filteredList.add(hero);
                }
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HeroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hero, parent, false);
        return new HeroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HeroViewHolder holder, int position) {
        Hero hero = filteredList.get(position);
        holder.tvName.setText(hero.getName());
        holder.tvPublisher.setText(hero.getPublisher());

        if (!hero.getImageUrl().isEmpty()) {
            Picasso.get()
                    .load(hero.getImageUrl())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_delete)
                    .into(holder.ivThumb);
        } else {
            holder.ivThumb.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onHeroClick(hero);
            }
        });
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    static class HeroViewHolder extends RecyclerView.ViewHolder {
        ImageView ivThumb;
        TextView tvName, tvPublisher;

        HeroViewHolder(@NonNull View itemView) {
            super(itemView);
            ivThumb = itemView.findViewById(R.id.ivHeroThumb);
            tvName = itemView.findViewById(R.id.tvHeroName);
            tvPublisher = itemView.findViewById(R.id.tvHeroPublisher);
        }
    }
}