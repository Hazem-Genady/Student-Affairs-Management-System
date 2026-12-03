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

    // ===================== Yoel Ayman: Course Validations =====================
    public boolean checkCapacity() {
        // TODO (Yoel Ayman): Return true if registrations.size() < courseCapacity
        return false;
    }

    public boolean checkPrerequisites(Student s) {
        // TODO (Yoel Ayman): Return true if prerequisites is empty OR student s passed every prerequisite (grade >= 50)
        return false;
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
