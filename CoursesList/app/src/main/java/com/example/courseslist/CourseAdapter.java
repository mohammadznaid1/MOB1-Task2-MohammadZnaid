package com.example.courseslist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CourseAdapter extends
        RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private final ArrayList<Course> courses;

    public CourseAdapter(ArrayList<Course> courses) {
        this.courses = courses;
    }

    public static class CourseViewHolder
            extends RecyclerView.ViewHolder {

        ImageView courseImage;
        TextView courseName;
        TextView courseCount;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);

            courseImage = itemView.findViewById(R.id.course_image);
            courseName = itemView.findViewById(R.id.course_name);
            courseCount = itemView.findViewById(R.id.course_count);
        }
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);

        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull CourseViewHolder holder, int position) {

        Course course = courses.get(position);

        holder.courseImage.setImageResource(
                course.getImageResourceId());

        holder.courseName.setText(
                course.getStringResourceId());

        holder.courseCount.setText(
                String.valueOf(course.getCourseCount()));
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }
}