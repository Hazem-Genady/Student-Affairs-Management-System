package sams;

import java.io.Serializable;
import java.util.ArrayList;

public class Admin extends User implements Serializable {

    //---------------------Constructor---------------------//
    public Admin(String id, String name, String email, String password) {
        super(id, name, email, password, "ADMIN");
    }

    // ===================== John Adel: Student Management (Modules 1.a & 4.a) =====================
    public boolean addStudent(FileManager fm, Student s) {
        // TODO (John Adel): Check ID uniqueness in fm.users, add s, and FileManager.saveData(fm)
        return false;
    }

    public boolean updateStudent(FileManager fm, String id, String newName, int newLevel) {
        // TODO (John Adel): Find student by id in fm.users, update name & level, and FileManager.saveData(fm)
        return false;
    }

    public boolean deleteStudent(FileManager fm, String id) {
        // TODO (John Adel): Find student by id in fm.users, remove it, and FileManager.saveData(fm)
        return false;
    }

    public ArrayList<Student> listStudents(FileManager fm) {
        // TODO (John Adel): Loop over fm.users and process instanceof Student
        return null;
    }

    public Student searchStudent(FileManager fm, String keyword) {
        // TODO (John Adel): Search by id or name in fm.users and return matching Student (or null)
        return null;
    }

    public String generateStudentReport(FileManager fm, String filterType, String value) {
        // TODO (John Adel): Filter students by "LEVEL", "DEPT", or "PROGRAM" matching value
        return null;
    }

    // ===================== Mostafa Mahmoud: Departments & Courses (Modules 1.b & 1.c) =====================
    public boolean manageDepartment(FileManager fm, Department d) {
        // TODO (Mostafa Mahmoud): Check duplicate deptId in fm.departments, add d, and FileManager.saveData(fm)
        return false;
    }

    public boolean addCourse(FileManager fm, Course c) {
        // TODO (Mostafa Mahmoud): Check duplicate courseCode in fm.courses, add c, and FileManager.saveData(fm)
        return false;
    }

    public boolean deleteCourse(FileManager fm, Course c) {
        // TODO (Mostafa Mahmoud): Find Course by courseCode in fm.courses, Check That getRegistration().isEmpty(),remove it, and FileManager.saveData(fm)
        return false;
    }

    public boolean updateCourse(FileManager fm, String code, String newTitle, int newCapacity) {
        // TODO (Mostafa Mahmoud): Find course by code in fm.courses, update title & capacity, and FileManager.saveData(fm)
        return false;
    }

    public ArrayList<Course> listCourses(FileManager fm) {
        // TODO (Mostafa Mahmoud): Loop over fm.courses and list all courses
        return null;
    }

    public Course searchCourse(FileManager fm, String code) {
        // TODO (Mostafa Mahmoud): Find course by code in fm.courses and return it (or null)
        return null;
    }

    // ===================== John Yasser: Course Registration (Modules 2.a & 2.b) =====================
    public boolean registerStudent(FileManager fm, Student s, Course c) {
        // TODO (John Yasser):
        // 1. Check s is not already registered in c
        // 2. Check c.checkCapacity() && c.checkPrerequisites(s)
        // 3. Create new Registration(s, c), add to fm.registrations, s.getRegistrations(), and c.getRegistrations()
        // 4. Call FileManager.saveData(fm) and return true
        return false;
    }

    public boolean removeCourseFromStudent(FileManager fm, Student s, Course c) {
        // TODO (John Yasser): Find Registration linking s & c, remove from fm, s, and c lists, then FileManager.saveData(fm)
        return false;
    }

    //---------------------Getters & Overrides---------------------//
    @Override
    public String getFullDetails() {
        return "Role: Admin\n"
                + "ID: " + getId() + "\n"
                + "Name: " + getName() + "\n"
                + "Email: " + getEmail();
    }
}
