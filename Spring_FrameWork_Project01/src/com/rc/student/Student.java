package com.rc.student;

public class Student {

    private String sname;
    private Course course;

    public Student(String sname, Course course) {
        this.sname = sname;
        this.course = course;
    }

    public String getsname() {
        return sname;
    }

    public Course getCourse() {
        return course;
    }
}