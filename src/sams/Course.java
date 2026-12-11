package sams;

import java.io.Serializable;
import java.util.ArrayList;

public class Course implements Serializable {

    private String courseCode;
    private String courseTitle;
    private int courseCapacity;
    private ArrayList<Course> prerequisites;
    private ArrayList<Registration> registrations;

    //---------------------Constructor---------------------//
    public Course(String courseCode, String courseTitle, int courseCapacity) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.courseCapacity = courseCapacity;
        this.prerequisites = new ArrayList<>();
        this.registrations = new ArrayList<>();
    }

    // ===================== Uoeel Ayman: Course Validations =====================
    public boolean checkCapacity() {
        return registrations.size() < courseCapacity;
    }

    public boolean checkPrerequisites(Student s) {
        if (s == null) {
            return false;
        }
        // Every prerequisite must be passed (grade >= 50)
        for (Course prereq : prerequisites) {
            boolean passed = false;
            for (Registration r : s.getRegistrations()) {
                if (r.getCourse().getCourseCode().equalsIgnoreCase(prereq.getCourseCode())
                        && r.getGrade() >= 50) {
                    passed = true;
                    break;
                }
            }
            if (!passed) {
                return false;
            }
        }
        return true;
    }

    public void addPrerequisite(Course c) {
        if (c != null && !this.prerequisites.contains(c)) {
            this.prerequisites.add(c);
        }
    }

    //---------------------Getters & Setters---------------------//
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCourseCapacity() {
        return courseCapacity;
    }

    public ArrayList<Course> getPrerequisites() {
        return prerequisites;
    }

    public ArrayList<Registration> getRegistrations() {
        return registrations;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public void setCourseCapacity(int courseCapacity) {
        this.courseCapacity = courseCapacity;
    }

    @Override
    public String toString() {
        return this.courseCode + " - " + this.courseTitle;
    }
}