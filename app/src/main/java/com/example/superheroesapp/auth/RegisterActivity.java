package com.example.superheroesapp.auth;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.superheroesapp.R;
import com.example.superheroesapp.model.AuthResponse;
import com.example.superheroesapp.model.RegisterRequest;
import com.example.superheroesapp.network.ApiClient;
import com.example.superheroesapp.network.AuthApiService;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etName, etEmail, etPassword, etBirthdate;
    private Button btnRegister;
    private TextView tvBackToLogin;
    private AuthApiService authApiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etRegName);
        etEmail = findViewById(R.id.etRegEmail);
        etPassword = findViewById(R.id.etRegPassword);
        etBirthdate = findViewById(R.id.etRegBirthdate);
        btnRegister = findViewById(R.id.btnRegister);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        authApiService = ApiClient.getClient().create(AuthApiService.class);

        etBirthdate.setOnClickListener(v -> showDatePicker());
        btnRegister.setOnClickListener(v -> validateAndRegister());
        tvBackToLogin.setOnClickListener(v -> finish());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String dateStr = String.format(
                            Locale.getDefault(),
                            "%04d-%02d-%02d",
                            selectedYear,
                            selectedMonth + 1,
                            selectedDay
                    );
                    etBirthdate.setText(dateStr);
                    etBirthdate.setError(null);
                },
                year,
                month,
                day
        );
        dialog.show();
    }

    private void validateAndRegister() {
        String name = etName.getText() != null ? etName.getText().toString().trim() : "";
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";
        String birthdate = etBirthdate.getText() != null ? etBirthdate.getText().toString().trim() : "";

        if (name.isEmpty()) {
            etName.setError("El nombre es obligatorio");
            etName.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError("El correo es obligatorio");
            etEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Ingrese un correo válido");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("La contraseña es obligatoria");
            etPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Debe tener al menos 6 caracteres");
            etPassword.requestFocus();
            return;
        }

        if (birthdate.isEmpty()) {
            etBirthdate.setError("Seleccione su fecha de nacimiento");
            etBirthdate.requestFocus();
            return;
        }

        btnRegister.setEnabled(false);
        RegisterRequest request = new RegisterRequest(name, email, password, birthdate);

        authApiService.register(request).enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                btnRegister.setEnabled(true);
                if (response.isSuccessful()) {
                    Toast.makeText(RegisterActivity.this, "Registro exitoso, ahora inicia sesión", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this, "No se pudo registrar. Revisa los datos o el correo", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                btnRegister.setEnabled(true);
                Toast.makeText(RegisterActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}