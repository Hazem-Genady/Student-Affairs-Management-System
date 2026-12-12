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
        //Validate input objects and grade
        if (fm == null || s == null || c == null) {
            return false;
        }
        if (!Double.isFinite(grade) || grade < 0.0 || grade > 100.0) {
            return false;
        }

        //Check course registrations
        if (c.getRegistrations() == null) {
            return false;
        }

        //Find the student's registration
        for (Registration reg : c.getRegistrations()) {
            if (reg == null || reg.getStudent() == null) {
                continue;
            }
            String registeredId = reg.getStudent().getId();
            String studentId = s.getId();
            if (registeredId != null && studentId != null && registeredId.equalsIgnoreCase(studentId)) {
                //Update the grade
                reg.setGrade(grade);

                //Save Data
                FileManager.saveData(fm);

                return true;
            }
        }

        //If Student is'nt regestired in the course
        return false;
    }

    public boolean recordAttendance(FileManager fm, Student s, Course c, String attendanceEntry) {
        // TODO (Youssef Ashraf): Find Registration for s & c, call addAttendance(attendanceEntry), and FileManager.saveData(fm)
        //Validate input
        if (fm == null || s == null || c == null || attendanceEntry == null || attendanceEntry.trim().isEmpty()) {
            return false;
        }

        //Check course registrations
        if (c.getRegistrations() == null) {
            return false;
        }

        //Find the student's registration
        for (Registration reg : c.getRegistrations()) {
            if (reg == null || reg.getStudent() == null) {
                continue;
            }
            String registeredId = reg.getStudent().getId();
            String studentId = s.getId();
            if (registeredId != null && studentId != null && registeredId.equalsIgnoreCase(studentId)) {
                //Add attendance record
                reg.addAttendance(attendanceEntry.trim());

                //Save Data
                FileManager.saveData(fm);

                return true;
            }
        }

        //If Student is'nt regestired in the course
        return false;
    }

    public String generateAttendanceReport(FileManager fm, Course c) {
        // TODO (Youssef Ashraf): Build and return attendance report string for all students in course c
        //Validate course
        if (c == null) {
            return "Error: Invalid course.";
        }

        //Check registrations
        if (c.getRegistrations() == null || c.getRegistrations().isEmpty()) {
            return "No students are currently registered in this course.";
        }

        //Building the report
        StringBuilder report = new StringBuilder();

        report.append("#ATTENDANCE REPORT#\n");

        report.append("Course: ").append(c.getCourseTitle()).append("\n");
        report.append("Course Code: ").append(c.getCourseCode()).append("\n\n");

        //Process each registration
        for (Registration reg : c.getRegistrations()) {
            if (reg == null || reg.getStudent() == null) {
                continue;
            }
            Student student = reg.getStudent();
            report.append("----------------------------------------\n");
            report.append("Student ID: ").append(student.getId()).append("\n");
            report.append("Student Name: ").append(student.getName()).append("\n");
            if (reg.getAttendanceRecord() == null || reg.getAttendanceRecord().isEmpty()) {
                report.append("Total Lectures: 0\n");
                report.append("Attendance: No records available.\n");
            } else {
                report.append("Total Lectures: ")
                      .append(reg.getAttendanceRecord().size())
                      .append("\n");
                
                report.append("Attendance Details:\n");

                int count = 1;

                for (String entry : reg.getAttendanceRecord()) {
                    report.append(count++)
                          .append(". ")
                          .append(entry)
                          .append("\n");
                }
            }

            report.append("\n");
        }
        report.append("#END OF REPORT#\n");

        //Return the report
        return report.toString();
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
