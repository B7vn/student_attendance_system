package com.example.student_attendance_system.models;

public class ActiveLecturer extends Lecturer {

    public ActiveLecturer(int id, String username, String email, String phone, String password, String role, boolean status, String lecturerId) {
        super(id, username, email, phone, password, role, status, lecturerId);
    }

    public ActiveLecturer() {
    }
    public static ActiveLecturer lecturer;

    public static ActiveLecturer getInstance(){
       if(lecturer == null)
       {
           lecturer = new ActiveLecturer();
           return lecturer;
       }
       return lecturer;
    }
}
