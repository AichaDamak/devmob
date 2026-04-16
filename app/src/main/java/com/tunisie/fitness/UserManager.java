package com.tunisie.fitness;

import android.content.Context;
import android.content.SharedPreferences;

public class UserManager {

    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_LOGGED_IN = "isLoggedIn";

    private SharedPreferences prefs;

    public UserManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean register(String username, String password) {
        if (prefs.contains(KEY_USERNAME)) {
            return false; // un compte existe déjà
        }
        prefs.edit()
                .putString(KEY_USERNAME, username)
                .putString(KEY_PASSWORD, password)
                .apply();
        return true;
    }

    public boolean login(String username, String password) {
        String savedUser = prefs.getString(KEY_USERNAME, "");
        String savedPass = prefs.getString(KEY_PASSWORD, "");
        if (username.equals(savedUser) && password.equals(savedPass)) {
            prefs.edit().putBoolean(KEY_LOGGED_IN, true).apply();
            return true;
        }
        return false;
    }

    public void logout(Context context) {
        prefs.edit().putBoolean(KEY_LOGGED_IN, false).apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_LOGGED_IN, false);
    }
}
