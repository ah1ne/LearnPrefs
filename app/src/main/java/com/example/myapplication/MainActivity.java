package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends BaseActivity {

    private PrefsManager prefsManager;
    private LessonAdapter adapter;
    private String currentLanguage; // اللغة اللي انفتحت فيها الشاشة

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // عشان المحتوى ما يطلع تحت شريط الحالة
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        prefsManager = new PrefsManager(this);
        currentLanguage = prefsManager.getLanguage();

        // قراءة الحجم المحفوظ
        float textSize = PrefsManager.sizeToSp(prefsManager.getTextSize());

        RecyclerView recyclerView = findViewById(R.id.rvLessons);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LessonAdapter(loadLessons(), textSize);
        recyclerView.setAdapter(adapter);

        Button btnSettings = findViewById(R.id.btnSettings);
        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SettingsActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // لما نرجع من شاشة الإعدادات:
        if (!prefsManager.getLanguage().equals(currentLanguage)) {
            recreate(); // اللغة تغيرت -> نعيد بناء الشاشة باللغة الجديدة
        } else {
            adapter.setTextSize(PrefsManager.sizeToSp(prefsManager.getTextSize()));
        }
    }

    // المحتوى التعليمي موجود بملفات strings (إنجليزي + عربي)
    private List<Lesson> loadLessons() {
        String[] titles = getResources().getStringArray(R.array.lesson_titles);
        String[] contents = getResources().getStringArray(R.array.lesson_contents);

        List<Lesson> list = new ArrayList<>();
        for (int i = 0; i < titles.length; i++) {
            list.add(new Lesson(titles[i], contents[i]));
        }
        return list;
    }
}
