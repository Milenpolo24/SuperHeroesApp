package com.example.superheroesapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.superheroesapp.R;

import java.util.ArrayList;
import java.util.List;

public class SolicitarFragment extends Fragment {

    private Spinner spinnerOpciones;
    private Button btnEnviarSolicitud;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_solicitar, container, false);

        spinnerOpciones = view.findViewById(R.id.spinnerOpciones);
        btnEnviarSolicitud = view.findViewById(R.id.btnEnviarSolicitud);

        List<String> opciones = new ArrayList<>();
        opciones.add("Seleccione una opción");
        opciones.add("Patrullaje con Batman");
        opciones.add("Rescate con Superman");
        opciones.add("Soporte tecnológico con Iron Man");
        opciones.add("Defensa amazónica con Wonder Woman");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                opciones
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerOpciones.setAdapter(adapter);

        btnEnviarSolicitud.setOnClickListener(v -> {
            int posicion = spinnerOpciones.getSelectedItemPosition();
            if (posicion <= 0) {
                Toast.makeText(requireContext(), "Por favor selecciona una opción", Toast.LENGTH_SHORT).show();
                return;
            }
            String seleccion = spinnerOpciones.getSelectedItem().toString();
            Toast.makeText(requireContext(), "Solicitud enviada: " + seleccion, Toast.LENGTH_LONG).show();
        });

        return view;
    }
}