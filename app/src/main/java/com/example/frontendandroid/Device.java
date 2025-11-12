package com.example.frontendandroid;

public class Device {
    private boolean data;
    private boolean battery;
    private boolean error;
    private boolean trigger;
    private String _id;
    private String device;
    private String location;
    private String user;
    private String createdAt;
    private int __v;

    // Getters y setters para cada campo
    public boolean Data() {
        return data;
    }

    public void setData(boolean data) {
        this.data = data;
    }

    public boolean Battery() {
        return battery;
    }

    public void setBattery(boolean battery) {
        this.battery = battery;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public boolean isFired() {
        return trigger;
    }

    public void setFired(boolean trigger) {
        this.trigger = trigger;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public int get__v() {
        return __v;
    }

    public void set__v(int __v) {
        this.__v = __v;
    }
}
