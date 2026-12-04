package com.example.superheroesapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.superheroesapp.R;
import com.example.superheroesapp.auth.LoginActivity;
import com.example.superheroesapp.utils.SessionManager;

public class ConfigFragment extends Fragment {

    private TextView tvName, tvEmail, tvBirthdate;
    private Button btnLogout;
    private SessionManager sessionManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_config, container, false);

        sessionManager = new SessionManager(requireContext());

        tvName = view.findViewById(R.id.tvConfigName);
        tvEmail = view.findViewById(R.id.tvConfigEmail);
        tvBirthdate = view.findViewById(R.id.tvConfigBirthdate);
        btnLogout = view.findViewById(R.id.btnLogout);

        tvName.setText("Nombre: " + sessionManager.getName());
        tvEmail.setText("Correo: " + sessionManager.getEmail());
        tvBirthdate.setText("Fecha de nacimiento: " + sessionManager.getBirthdate());

        btnLogout.setOnClickListener(v -> {
            sessionManager.clearSession();
            Intent intent = new Intent(requireActivity(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        return view;
    }
}