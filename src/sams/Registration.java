package sams;

import java.io.Serializable;
import java.util.ArrayList;

public class Registration implements Serializable {

    private Student student;
    private Course course;
    private double grade;
    private ArrayList<String> attendanceRecord;

    //---------------------Constructor---------------------//
    public Registration(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = -1; // -1 indicates no grade recorded yet
        this.attendanceRecord = new ArrayList<>();
    }

    //---------------------Methods---------------------//
    public void setGrade(double grade) {
        if (Double.isFinite(grade) && grade >= 0.0 && grade <= 100.0) {
            this.grade = grade;
        }
    }

    public void addAttendance(String record) {
        if (record != null && !record.trim().isEmpty()) {
            this.attendanceRecord.add(record);
        }
    }

    //---------------------Getters---------------------//
    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public double getGrade() {
        return grade;
    }

    public ArrayList<String> getAttendanceRecord() {
        return attendanceRecord;
    }
}
