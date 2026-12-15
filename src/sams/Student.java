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

    // ===================== Uoeel Ayman: Student Portal =====================
    public String viewAcademicHistory() {
        if (registrations == null || registrations.isEmpty()) {
            return "No registered courses yet.";
        }

        StringBuilder report = new StringBuilder();
        for (Registration r : registrations) {
            report.append("Course: ").append(r.getCourse()).append("\n");

            if (r.getGrade() < 0) {
                report.append("Grade: Not Yet Graded\n");
            } else {
                report.append("Grade: ").append(r.getGrade())
                        .append(r.getGrade() >= 50 ? " (Passed)" : " (Failed)")
                        .append("\n");
            }

            report.append("Attendance: ").append(r.getAttendanceRecord()).append("\n\n");
        }
        return report.toString();
    }

    public boolean updateStudentProfile(FileManager fm, String newName, String newEmail, String newPassword) {
        if (fm == null || fm.users == null
                || newName == null || newName.trim().isEmpty()
                || newEmail == null || !newEmail.trim().contains("@")
                || newPassword == null || newPassword.trim().isEmpty()) {
            return false;
        }

        String trimmedEmail = newEmail.trim();
        for (User u : fm.users) {
            if (u != null && u != this && u.getEmail() != null
                    && u.getEmail().trim().equalsIgnoreCase(trimmedEmail)) {
                return false;
            }
        }

        super.updateProfile(newName.trim(), trimmedEmail, newPassword);
        FileManager.saveData(fm);
        return true;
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
        if (level >= 1 && level <= 6) {
            this.level = level;
        }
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
