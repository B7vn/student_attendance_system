package com.example.student_attendance_system.models;

public class Lecturer extends Users  {
    private String lecturerId;

    public Lecturer() {
    }

    public Lecturer(int id, String username, String email, String phone, String password, String role, boolean status, String lecturerId) {
        super(id, username, email, phone, password, role, status);
        this.lecturerId = lecturerId;
    }

    public String getLecturerId() {
        return lecturerId;
    }

    public void setLecturerId(String lecturerId) {
        this.lecturerId = lecturerId;
    }
}
