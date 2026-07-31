package com.example.student_attendance_system.models;

public class Student {
    String indexNumber, program;

    public Student() {

    }

    public Student(String indexNumber, String program) {
        this.indexNumber = indexNumber;
        this.program = program;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public String getIndexNumber() {
        return indexNumber;
    }

    public void setIndexNumber(String indexNumber) {
        this.indexNumber = indexNumber;
    }
}
