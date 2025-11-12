package com.example.frontendandroid;

import com.example.frontendandroid.Device;
import com.example.frontendandroid.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {

    // Clientes (Usuarios)
    @POST("/users")
    Call<Void> createUser(@Body User user);

    @GET("/api/users")
    Call<List<User>> getUsers();

    @GET("/users/{id}")
    Call<User> getUser(@Path("id") String userId);

    @PUT("/users/{id}")
    Call<Void> updateUser(@Path("id") String userId, @Body User user);

    @DELETE("/users/{id}")
    Call<Void> deleteUser(@Path("id") String userId);

    // Dispositivos
    @POST("/api/devices")
    Call<Void> createDevice(@Body Device device);

    @GET("/api/devices")
    Call<List<Device>> getDevices();

    @GET("{code}")
    Call<UserResponse> getUserDevices(@Path("code") String code);

    @GET("historial/cambios/{deviceId}")
    Call<CambioResponse> getDeviceChanges(@Path("deviceId") String deviceId);

}
