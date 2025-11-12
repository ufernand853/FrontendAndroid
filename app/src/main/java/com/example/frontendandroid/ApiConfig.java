package com.example.frontendandroid;

import android.content.Context;
import android.content.SharedPreferences;

public class ApiConfig {
    private static final String PREFS_NAME = "AppPrefs";
    private static final String API_KEY = "api_base_url";
    private static final String DEFAULT_API_URL = "http://192.168.24.52:5000/api/";

    public static String getApiBaseUrl(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getString(API_KEY, DEFAULT_API_URL);
    }

    public static void setApiBaseUrl(Context context, String newUrl) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(API_KEY, newUrl).apply();
    }
}