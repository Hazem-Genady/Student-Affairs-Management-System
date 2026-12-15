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

    public boolean addPrerequisite(Course c) {
        if (c == null || c.getCourseCode() == null || c.getCourseCode().trim().isEmpty()) {
            return false;
        }
        String newCode = c.getCourseCode().trim();
        // Prevent adding the course as a prerequisite to itself
        if (this.courseCode != null && this.courseCode.trim().equalsIgnoreCase(newCode)) {
            return false;
        }
        // Prevent duplicate prerequisites
        for (Course existing : this.prerequisites) {
            if (existing != null && existing.getCourseCode() != null
                    && existing.getCourseCode().trim().equalsIgnoreCase(newCode)) {
                return false;
            }
        }
        // Prevent direct circular dependency (c already requires this course)
        if (c.getPrerequisites() != null && this.courseCode != null) {
            for (Course reverse : c.getPrerequisites()) {
                if (reverse != null && reverse.getCourseCode() != null
                        && reverse.getCourseCode().trim().equalsIgnoreCase(this.courseCode.trim())) {
                    return false;
                }
            }
        }
        this.prerequisites.add(c);
        return true;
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
        if (courseTitle != null && !courseTitle.trim().isEmpty()) {
            this.courseTitle = courseTitle.trim();
        }
    }

    public void setCourseCapacity(int courseCapacity) {
        int minCapacity = (registrations != null) ? registrations.size() : 0;
        if (courseCapacity > 0 && courseCapacity >= minCapacity) {
            this.courseCapacity = courseCapacity;
        }
    }

    @Override
    public String toString() {
        return this.courseCode + " - " + this.courseTitle;
    }
}
