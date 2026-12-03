package sams;

import java.io.Serializable;
import java.util.ArrayList;

public class Student extends User implements Serializable {

    private int level;
    private Department department;
    private Program program;
    private ArrayList<Registration> registrations;

    //---------------------Constructor---------------------//
    public Student(String id, String name, String email, String password, int level, Department department, Program program) {
        super(id, name, email, password, "STUDENT");
        this.level = level;
        this.department = department;
        this.program = program;
        this.registrations = new ArrayList<>();
    }

    // ===================== Yoel Ayman: Student Portal =====================
    public String viewAcademicHistory() {
        // TODO (Yoel Ayman): Return formatted string of student's registered courses, grades, and attendance
        return "";
    }

    public boolean updateStudentProfile(FileManager fm, String newName, String newEmail, String newPassword) {
        // TODO (Yoel Ayman): Validate inputs are not empty, call super.updateProfile(...), and FileManager.saveData(fm)
        return false;
    }

    //---------------------Getters & Setters---------------------//
    public int getLevel() {
        return level;
    }

    public Department getDepartment() {
        return department;
    }

    public Program getProgram() {
        return program;
    }

    public ArrayList<Registration> getRegistrations() {
        return registrations;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public String getFullDetails() {
        String deptName = (department != null) ? department.getDeptName() : "N/A";
        String progName = (program != null) ? program.getProgramName() : "N/A";
        int coursesCount = (registrations != null) ? registrations.size() : 0;

        return "Role: Student\n"
                + "ID: " + getId() + "\n"
                + "Name: " + getName() + "\n"
                + "Email: " + getEmail() + "\n"
                + "Level: " + level + "\n"
                + "Department: " + deptName + "\n"
                + "Program: " + progName + "\n"
                + "Registered Courses: " + coursesCount;
    }
}
