package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * كلاس مسؤول عن حفظ وقراءة إعدادات المستخدم باستخدام SharedPreferences
 */
public class PrefsManager {

    private static final String PREFS_NAME = "user_settings";
    private static final String KEY_LANGUAGE = "language";
    private static final String KEY_TEXT_SIZE = "text_size";

    // قيم حجم الخط
    public static final String SIZE_SMALL = "small";
    public static final String SIZE_MEDIUM = "medium";
    public static final String SIZE_LARGE = "large";

    private final SharedPreferences prefs;

    public PrefsManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // ---------- اللغة ----------
    public void saveLanguage(String lang) {
        prefs.edit().putString(KEY_LANGUAGE, lang).apply();
    }

    public String getLanguage() {
        return prefs.getString(KEY_LANGUAGE, "en"); // الافتراضي إنجليزي
    }

    // ---------- حجم الخط ----------
    public void saveTextSize(String size) {
        prefs.edit().putString(KEY_TEXT_SIZE, size).apply();
    }

    public String getTextSize() {
        return prefs.getString(KEY_TEXT_SIZE, SIZE_MEDIUM); // الافتراضي متوسط
    }

    // تحويل حجم الخط من اسم إلى رقم (sp)
    public static float sizeToSp(String size) {
        switch (size) {
            case SIZE_SMALL:
                return 14f;
            case SIZE_LARGE:
                return 22f;
            default:
                return 18f;
        }
    }
}
