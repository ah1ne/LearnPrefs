package com.example.myapplication;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LessonAdapter extends RecyclerView.Adapter<LessonAdapter.LessonViewHolder> {

    private final List<Lesson> lessons;
    private float textSizeSp;

    public LessonAdapter(List<Lesson> lessons, float textSizeSp) {
        this.lessons = lessons;
        this.textSizeSp = textSizeSp;
    }

    // لما المستخدم يغير حجم الخط، بنحدث القائمة
    public void setTextSize(float textSizeSp) {
        this.textSizeSp = textSizeSp;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LessonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lesson, parent, false);
        return new LessonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LessonViewHolder holder, int position) {
        Lesson lesson = lessons.get(position);
        holder.tvTitle.setText(lesson.getTitle());
        holder.tvContent.setText(lesson.getContent());

        // تطبيق حجم الخط المحفوظ
        holder.tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSizeSp + 4);
        holder.tvContent.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSizeSp);
    }

    @Override
    public int getItemCount() {
        return lessons.size();
    }

    static class LessonViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent;

        LessonViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvLessonTitle);
            tvContent = itemView.findViewById(R.id.tvLessonContent);
        }
    }
}
