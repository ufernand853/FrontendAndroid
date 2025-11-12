package com.example.frontendandroid;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ConfigApiActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "AppPrefs";
    private static final String API_KEY = "api_base_url";

    private EditText editApiBaseUrl;
    private Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_config_api);

        editApiBaseUrl = findViewById(R.id.editApiBaseUrl);
        btnGuardar = findViewById(R.id.btnGuardarApiUrl);

        // Cargar URL guardada si existe
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedUrl = prefs.getString(API_KEY, "");
        editApiBaseUrl.setText(savedUrl);

        btnGuardar.setOnClickListener(v -> {
            String nuevaUrl = editApiBaseUrl.getText().toString().trim();

            if (!nuevaUrl.isEmpty()) {

                prefs.edit().putString(API_KEY, nuevaUrl).apply();
                ApiConfig.setApiBaseUrl(this, nuevaUrl);
                Toast.makeText(this, "URL guardada correctamente", Toast.LENGTH_SHORT).show();
                finish(); // Cerramos la actividad
            } else {
                Toast.makeText(this, "La URL no puede estar vacía", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

