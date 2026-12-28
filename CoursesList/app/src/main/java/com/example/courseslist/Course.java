package com.example.courseslist;

public class Course {

    private final int imageResourceId;
    private final int stringResourceId;
    private final int courseCount;

    public Course(int imageResourceId, int stringResourceId, int courseCount) {
        this.imageResourceId = imageResourceId;
        this.stringResourceId = stringResourceId;
        this.courseCount = courseCount;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }

    public int getStringResourceId() {
        return stringResourceId;
    }

    public int getCourseCount() {
        return courseCount;
    }
}