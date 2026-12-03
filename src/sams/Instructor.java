package sams;

import java.io.Serializable;

public class Instructor extends User implements Serializable {

    private Department department;

    //---------------------Constructor---------------------//
    public Instructor(String id, String name, String email, String password, Department department) {
        super(id, name, email, password, "INSTRUCTOR");
        this.department = department;
    }

    // ===================== Youssef Ashraf: Grades & Attendance (Modules 3 & 4.b) =====================
    public boolean recordGrade(FileManager fm, Student s, Course c, double grade) {
        // TODO (Youssef Ashraf): Validate grade (0 to 100), find Registration for s & c, call setGrade(grade), and FileManager.saveData(fm)
        return false;
    }

    public boolean recordAttendance(FileManager fm, Student s, Course c, String attendanceEntry) {
        // TODO (Youssef Ashraf): Find Registration for s & c, call addAttendance(attendanceEntry), and FileManager.saveData(fm)
        return false;
    }

    public String generateAttendanceReport(FileManager fm, Course c) {
        // TODO (Youssef Ashraf): Build and return attendance report string for all students in course c
        return "";
    }

    //---------------------Getters & Setters---------------------//
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String getFullDetails() {
        String deptName = (department != null) ? department.getDeptName() : "N/A";
        return "Role: Instructor\n"
                + "ID: " + getId() + "\n"
                + "Name: " + getName() + "\n"
                + "Email: " + getEmail() + "\n"
                + "Department: " + deptName;
    }
}
