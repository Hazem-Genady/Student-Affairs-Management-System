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

    public boolean manageDepartment(FileManager fm, Department d) {
    if (fm == null || d == null || d.getDeptId() == null || d.getDeptId().trim().isEmpty()) {
        return false;
    }
    for (Department dept : fm.departments) {
        if (dept.getDeptId().equalsIgnoreCase(d.getDeptId().trim())) {
            return false;
        }
    }
    fm.departments.add(d);
    FileManager.saveData(fm);
    return true;
}

public boolean addCourse(FileManager fm, Course c) {
    if (fm == null || c == null || c.getCourseCode() == null
            || c.getCourseCode().trim().isEmpty() || c.getCourseCapacity() <= 0) {
        return false;
    }
    for (Course course : fm.courses) {
        if (course.getCourseCode().equalsIgnoreCase(c.getCourseCode().trim())) {
            return false;
        }
    }
    fm.courses.add(c);
    FileManager.saveData(fm);
    return true;
}

public boolean deleteCourse(FileManager fm, Course c) {
    if (fm == null || c == null || c.getCourseCode() == null
            || c.getCourseCode().trim().isEmpty()) {
        return false;
    }
    Course target = null;
    for (Course course : fm.courses) {
        if (course.getCourseCode().equalsIgnoreCase(c.getCourseCode().trim())) {
            target = course;
            break;
        }
    }
    if (target == null) {
        return false;
    }
    if (!target.getRegistrations().isEmpty()) {
        return false;
    }
    fm.courses.remove(target);
    FileManager.saveData(fm);
    return true;
}

public boolean updateCourse(FileManager fm, String code, String newTitle, int newCapacity) {
    if (fm == null || code == null || code.trim().isEmpty()
            || newTitle == null || newTitle.trim().isEmpty() || newCapacity <= 0) {
        return false;
    }
    for (Course course : fm.courses) {
        if (course.getCourseCode().equalsIgnoreCase(code.trim())) {
            course.setCourseTitle(newTitle.trim());
            course.setCourseCapacity(newCapacity);
            FileManager.saveData(fm);
            return true;
        }
    }
    return false;
}

public ArrayList<Course> listCourses(FileManager fm) {
    if (fm == null || fm.courses == null) {
        return new ArrayList<>();
    }
    return fm.courses;
}

public Course searchCourse(FileManager fm, String code) {
    if (fm == null || code == null || code.trim().isEmpty()) {
        return null;
    }
    for (Course course : fm.courses) {
        if (course.getCourseCode().equalsIgnoreCase(code.trim())) {
            return course;
        }
    }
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
