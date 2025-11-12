package com.example.frontendandroid;

import java.util.List;

public class UserResponse {
    private List<Device> devices;
    private String _id;
    private String code;
    private String name;
    private String email;
    private String password;
    private String phone;
    private String createdAt;
    private int __v;

    // Getters y setters para cada campo
    public List<Device> getDevices() {
        return devices;
    }

    public void setDevices(List<Device> devices) {
        this.devices = devices;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getUserName() {
        return name;
    }

    // Otros getters y setters para los campos restantes...
}

