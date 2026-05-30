package com.smartlearn.model;

public class Course {

    private int courseId;
    private String title;
    private String description;
    private String instructor;
    private int createdBy;

    public Course() {
    }

    public Course(String title, String description, String instructor, int createdBy) {
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.createdBy = createdBy;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }
}
