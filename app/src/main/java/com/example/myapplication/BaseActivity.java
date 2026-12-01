package com.example.myapplication;

import android.content.Context;
import android.content.res.Configuration;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

/**
 * كل الشاشات بترث من هذا الكلاس، عشان تتطبق اللغة المحفوظة
 * تلقائياً أول ما تفتح أي شاشة.
 */
public class BaseActivity extends AppCompatActivity {

    @Override
    protected void attachBaseContext(Context newBase) {
        String lang = new PrefsManager(newBase).getLanguage();
        super.attachBaseContext(applyLocale(newBase, lang));
    }

    private Context applyLocale(Context context, String lang) {
        Locale locale = new Locale(lang);
        Locale.setDefault(locale);

        Configuration config = new Configuration(context.getResources().getConfiguration());
        config.setLocale(locale);
        config.setLayoutDirection(locale); // عشان العربي يصير من اليمين لليسار

        return context.createConfigurationContext(config);
    }
}
