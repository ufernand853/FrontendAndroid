package com.example.frontendandroid;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.List;

public class ClientActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private UserAdapter adapter;
    private Retrofit retrofit;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        String baseUrl = ApiConfig.getApiBaseUrl(this); // 'this' es el context

        retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl + "users/")  // Cambia la URL según tu backend
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        try {
            apiService = retrofit.create(ApiService.class);
        } catch (Exception e) {
            // Manejo de excepciones (por ejemplo, problemas de red, tiempo de espera, etc.)
            System.out.println("Excepción ocurrida onCreate Users: " + e.getLocalizedMessage());
        }
        fetchUsers();
    }

    private void fetchUsers() {
        try {
            apiService.getUsers().enqueue(new Callback<List<User>>() {
                @Override
                public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                    System.out.println(response);
                    if (response.isSuccessful()) {
                        List<User> users = response.body();
                        if (users != null) {
                            adapter = new UserAdapter(users);
                            recyclerView.setAdapter(adapter);
                        }
                    } else {
                        Toast.makeText(ClientActivity.this, "Error al obtener usuarios", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<List<User>> call, Throwable t) {
                    t.printStackTrace();
                    Toast.makeText(ClientActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        } catch (Exception e) {
            // Manejo de excepciones (por ejemplo, problemas de red, tiempo de espera, etc.)
            e.printStackTrace();
            System.out.println("Excepción ocurrida: " + e.getLocalizedMessage());
        }
    }
}
