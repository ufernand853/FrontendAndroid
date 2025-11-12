package com.example.frontendandroid;

import java.util.List;

public class User {

    private String _id;
    private String code;
    private String name;
    private String email;
    private String password;
    private String createdAt;
    private int __v;
    private String phone;
    private List<String> devices;

    // Constructor
    public User(String _id, String code,String name, String email, String password, String createdAt, int __v, String phone, List<String> devices) {
        this._id = _id;
        this.code=code;
        this.name = name;
        this.email = email;
        this.password = password;
        this.createdAt = createdAt;
        this.__v = __v;
        this.phone = phone;
        this.devices = devices;
    }

    // Getters y Setters
    public String getId() {
        return _id;
    }

    public void setId(String _id) {
        this._id = _id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public int getVersion() {
        return __v;
    }

    public void setVersion(int __v) {
        this.__v = __v;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<String> getDevices() {
        return devices;
    }

    public void setDevices(List<String> devices) {
        this.devices = devices;
    }
}
