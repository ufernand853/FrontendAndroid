package com.example.frontendandroid;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // Configurar la toolbar para mostrar el menú
        Toolbar toolbar = findViewById(R.id.main_toolbar);
        setSupportActionBar(toolbar);

        Button manageGoToDevices = findViewById(R.id.btnGoToSearchScreen);

        String baseUrl = ApiConfig.getApiBaseUrl(this); // 'this' es el context
        Log.d("API_URL", "Usando baseUrl: " + baseUrl);

        if (!baseUrl.contains("/api/")) {
            baseUrl = baseUrl + "/";
        }

        // Configurar Retrofit

        Retrofit retrofit = new Retrofit.Builder().baseUrl(baseUrl)  // Cambia esta URL según tu backend
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        // Navegar a la actividad para gestionar dispositivos
        manageGoToDevices.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DeviceActivity.class);
            startActivity(intent);
        });
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Manejar clics del menú
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_configurar_api) {
            Intent intent = new Intent(this, ConfigApiActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
