package com.example.myapplication;

import android.os.Bundle;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingsActivity extends BaseActivity {

    private PrefsManager prefsManager;
    private RadioGroup rgLanguage, rgTextSize;
    private TextView tvPreview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        prefsManager = new PrefsManager(this);
        rgLanguage = findViewById(R.id.rgLanguage);
        rgTextSize = findViewById(R.id.rgTextSize);
        tvPreview = findViewById(R.id.tvPreview);
        Button btnSave = findViewById(R.id.btnSave);

        // 1) عرض القيم المحفوظة حالياً
        loadSavedSettings();

        // 2) معاينة حجم الخط مباشرة عند الاختيار
        rgTextSize.setOnCheckedChangeListener((group, checkedId) ->
                updatePreview(getSelectedSize()));

        // 3) حفظ الإعدادات
        btnSave.setOnClickListener(v -> {
            String lang = (rgLanguage.getCheckedRadioButtonId() == R.id.rbArabic) ? "ar" : "en";
            prefsManager.saveLanguage(lang);
            prefsManager.saveTextSize(getSelectedSize());

            Toast.makeText(this, R.string.saved, Toast.LENGTH_SHORT).show();
            finish(); // الرجوع للشاشة الرئيسية
        });
    }

    private void loadSavedSettings() {
        if (prefsManager.getLanguage().equals("ar")) {
            rgLanguage.check(R.id.rbArabic);
        } else {
            rgLanguage.check(R.id.rbEnglish);
        }

        String size = prefsManager.getTextSize();
        if (size.equals(PrefsManager.SIZE_SMALL)) {
            rgTextSize.check(R.id.rbSmall);
        } else if (size.equals(PrefsManager.SIZE_LARGE)) {
            rgTextSize.check(R.id.rbLarge);
        } else {
            rgTextSize.check(R.id.rbMedium);
        }
        updatePreview(size);
    }

    private String getSelectedSize() {
        int id = rgTextSize.getCheckedRadioButtonId();
        if (id == R.id.rbSmall) return PrefsManager.SIZE_SMALL;
        if (id == R.id.rbLarge) return PrefsManager.SIZE_LARGE;
        return PrefsManager.SIZE_MEDIUM;
    }

    private void updatePreview(String size) {
        tvPreview.setTextSize(TypedValue.COMPLEX_UNIT_SP, PrefsManager.sizeToSp(size));
    }
}
