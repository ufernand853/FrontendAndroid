package com.example.frontendandroid;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DeviceActivity extends AppCompatActivity {
    private EditText etUserCode;
    private Button btnFetchDevices;
    private TextView tvUserName; // Nuevo campo para mostrar el nombre del usuario
    private RecyclerView rvDevices;
    private DeviceAdapter deviceAdapter;
    private ApiService apiService;
    private Handler handler = new Handler();
    private Runnable refreshRunnable;
    private static final int REFRESH_INTERVAL_MS = 15000; // Intervalo de 15 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_device);

        etUserCode = findViewById(R.id.etUserCode);
        btnFetchDevices = findViewById(R.id.btnFetchDevices);
        tvUserName = findViewById(R.id.tvUserName); // Referencia al TextView
        rvDevices = findViewById(R.id.rvDevices);

        rvDevices.setLayoutManager(new LinearLayoutManager(this));
        deviceAdapter = new DeviceAdapter(this);
        rvDevices.setAdapter(deviceAdapter);

        btnFetchDevices.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userCode = etUserCode.getText().toString().trim();
                if (!userCode.isEmpty()) {
                    fetchDevices(userCode);
                } else {
                    Toast.makeText(DeviceActivity.this, "Por favor ingresa un código de usuario", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Configuración para el refresco automático
        refreshRunnable = new Runnable() {
            @Override
            public void run() {
                String userCode = etUserCode.getText().toString().trim();
                if (!userCode.isEmpty()) {
                    fetchDevices(userCode);
                }
                handler.postDelayed(this, REFRESH_INTERVAL_MS);
            }
        };
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Inicia el refresco automático cuando la actividad se reanuda
        handler.post(refreshRunnable);
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Detiene el refresco automático cuando la actividad se pausa
        handler.removeCallbacks(refreshRunnable);
    }

    private void fetchDevices(String userCode) {

        String apiUrl = ApiConfig.getApiBaseUrl(this);
        Log.d("API_URL", "Usando baseUrl: " + apiUrl);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(apiUrl + "/users/code/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);

        apiService.getUserDevices(userCode).enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    UserResponse userResponse = response.body();

                    // Mostrar el nombre del usuario en el TextView
                    String userName = userResponse.getUserName(); // Asegúrate de que exista un método getUserName()
                    if (userName != null && !userName.isEmpty()) {
                        tvUserName.setVisibility(View.VISIBLE);
                        tvUserName.setText("Institucion : " + userName);
                    } else {
                        tvUserName.setVisibility(View.GONE);
                    }

                    // Actualizar la lista de dispositivos
                    List<Device> devices = userResponse.getDevices();
                    if (devices != null && !devices.isEmpty()) {
                        deviceAdapter.setDevices(devices);
                    } else {
                        Toast.makeText(DeviceActivity.this, "No se encontraron dispositivos", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(DeviceActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {
                Toast.makeText(DeviceActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
