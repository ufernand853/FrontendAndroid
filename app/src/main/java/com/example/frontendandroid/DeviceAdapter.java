package com.example.frontendandroid;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DeviceAdapter extends RecyclerView.Adapter<DeviceAdapter.DeviceViewHolder> {

    private List<Device> devices = new ArrayList<>();
    private Context context;

    public DeviceAdapter(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public DeviceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_device, parent, false);
        return new DeviceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DeviceViewHolder holder, int position) {
        Device device = devices.get(position);
        holder.bind(device);
    }

    @Override
    public int getItemCount() {
        return devices.size();
    }

    public void setDevices(List<Device> devices) {
        this.devices = devices;
        notifyDataSetChanged();
    }

    class DeviceViewHolder extends RecyclerView.ViewHolder {
        private TextView tvDeviceName;
        private TextView tvDeviceStatus;
        private TextView tvBatteryStatus;
        private TextView tvConnectionStatus;
        private TextView tvFiredStatus;
        private Button btnVerCambios;

        public DeviceViewHolder(@NonNull View itemView) {

            super(itemView);
            itemView.setBackgroundResource(R.drawable.device_item_back_rounded);

            tvDeviceName = itemView.findViewById(R.id.tvDeviceName);
            tvDeviceStatus = itemView.findViewById(R.id.tvDeviceStatus);
            tvBatteryStatus = itemView.findViewById(R.id.tvBatteryStatus);
            tvConnectionStatus = itemView.findViewById(R.id.tvConnectionStatus);
            tvFiredStatus = itemView.findViewById(R.id.tvFiredStatus);
            btnVerCambios = itemView.findViewById(R.id.btnVerCambios);

        }

        @SuppressLint("UseCompatLoadingForDrawables")
        public void bind(Device device) {
            // Configura el nombre del dispositivo
            //tvDeviceName.setText("Dispositivo: " + device.getDevice() + " - Ubicación: " + device.getLocation());
            tvDeviceName.setText("Paciente : " + device.getLocation());

            // Configura el estado general del dispositivo (isAlive y error)
            String status = "Sensor Humedad: " + (device.Data() ? "Conectado" : "Desconectado");

            Drawable drawableEnd = null;
            if (device.Data()) {
                drawableEnd = context.getResources().getDrawable(R.drawable.ic_android_green_24dp);
            }else {
                drawableEnd = context.getResources().getDrawable(R.drawable.ic_android_red_24dp);
            }
            //drawableEnd.setBounds(0, 0, drawableEnd.getIntrinsicWidth(), drawableEnd.getIntrinsicHeight());
            tvDeviceStatus.setCompoundDrawablesWithIntrinsicBounds(null, null, drawableEnd, null);
            tvDeviceStatus.setText(status);

            // Configura el estado de la batería


            if (device.Battery()) {
                drawableEnd=context.getResources().getDrawable(R.drawable.baseline_battery_dining_green_24);
            }else {
                drawableEnd=context.getResources().getDrawable(R.drawable.baseline_battery_dining_red_24);
            }
            tvBatteryStatus.setCompoundDrawablesWithIntrinsicBounds(null, null, drawableEnd, null);

            String batteryStatus = device.Battery() ? "Normal" : "Baja";
            tvBatteryStatus.setText("Batería: " + batteryStatus);


            // Activo
            if (device.isError()) {
                drawableEnd=context.getResources().getDrawable(R.drawable.baseline_link_inclusive_red_24);
            }else {
                drawableEnd=context.getResources().getDrawable(R.drawable.baseline_link_inclusive_green_24);
            }
            tvConnectionStatus.setCompoundDrawablesWithIntrinsicBounds(null, null, drawableEnd, null);

            String errorStatus = device.isError() ? "Conectado" : "Desconectado";
            tvConnectionStatus.setText("Estado Dispositivo: " + errorStatus);

            // Configura el estado de disparo
            String firedStatus = device.isFired() ? "Disparado" : "Normal";
            tvFiredStatus.setText("Estado Umbral: " + firedStatus);

            // Si el dispositivo está disparado, cambia el fondo a rojo y reproduce un sonido
            if (device.isFired()) {

                drawableEnd=context.getResources().getDrawable(R.drawable.baseline_add_alert__red24);

                itemView.setBackgroundColor(Color.RED);

                // Reproduce el sonido solo una vez (evitar múltiples reproducciones en scroll)
                MediaPlayer mediaPlayer = MediaPlayer.create(context, R.raw.alert_sound);
                mediaPlayer.setOnCompletionListener(mp -> {
                    mp.release(); // Libera el recurso después de que se complete el sonido
                });
                mediaPlayer.start();
            } else {
                drawableEnd=context.getResources().getDrawable(R.drawable.baseline_add_alert_green_24);
                // Restablece el color de fondo al valor predeterminado si no está disparado
                itemView.setBackgroundColor(Color.WHITE);
            }
            tvFiredStatus.setCompoundDrawablesWithIntrinsicBounds(null, null, drawableEnd, null);

            btnVerCambios.setOnClickListener(v -> {

                String baseUrl = ApiConfig.getApiBaseUrl(context); // 'this' es el context
                Log.d("API_URL", "Usando baseUrl: " + baseUrl);

                if (!baseUrl.contains("/api/")) {
                    baseUrl = baseUrl + "/";
                }

                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl(baseUrl) // usa tu URL dinámica
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();

                ApiService apiService = retrofit.create(ApiService.class);

                Log.d("DEVICE_ID", "Device ID: " + device.getDevice());

                apiService.getDeviceChanges(device.getDevice()).enqueue(new Callback<CambioResponse>() {
                    @Override
                    public void onResponse(Call<CambioResponse> call, Response<CambioResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            List<ChangeLogEntry> cambios = response.body().getCambios();

                            StringBuilder log = new StringBuilder("Últimos cambios:\n\n");
                            for (ChangeLogEntry c : cambios) {

                                OffsetDateTime odt = OffsetDateTime.parse(c.getTimestamp());

                                // Formatear al formato deseado
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                                String formattedDate = odt.format(formatter);
                                log.append("Fecha: ").append(formattedDate);


                                ChangeLogEntry.Changes ch = c.getChanges();
                                if (ch.getTrigger() != null)
                                    log.append(" | Trigger: ").append(ch.getTrigger());
                                if (ch.getBattery() != null)
                                    log.append(" | Battery: ").append(ch.getBattery());
                                if (ch.getError() != null)
                                    log.append(" | Error: ").append(ch.getError());

                                log.append("\n");
                            }

                            new AlertDialog.Builder(context)
                                    .setTitle("Cambios del dispositivo")
                                    .setMessage(log.toString())
                                    .setPositiveButton("Cerrar", null)
                                    .show();
                        } else {
                            Toast.makeText(context, "No se pudo obtener los cambios", Toast.LENGTH_SHORT).show();
                        }
                    }


                    @Override
                    public void onFailure(Call<CambioResponse> call, Throwable t) {
                        Toast.makeText(context, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            });

        }
    }
}
