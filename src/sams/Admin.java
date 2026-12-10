package sams;

import java.io.Serializable;
import java.util.ArrayList;

public class Admin extends User implements Serializable {

    // ---------------------Constructor---------------------//
    public Admin(String id, String name, String email, String password) {
        super(id, name, email, password, "ADMIN");
    }

    // ===================== John Adel: Student Management (Modules 1.a & 4.a)
    // =====================
    public boolean addStudent(FileManager fm, Student s) {
        if (fm == null || fm.users == null || s == null || s.getId() == null || s.getId().trim().isEmpty()) {
            return false;
        }

        for (User u : fm.users) {
            if (u.getId().trim().equalsIgnoreCase(s.getId().trim()))
                return false;
        }
        fm.users.add(s);
        FileManager.saveData(fm);
        return true;
    }

    public boolean updateStudent(FileManager fm, String id, String newName, int newLevel) {
        if (fm == null || fm.users == null || id == null || id.trim().isEmpty()
                || newName == null || newName.trim().isEmpty() || newLevel < 1 || newLevel > 6) {
            return false;
        }

        String targetId = id.trim();
        for (User u : fm.users) {
            if (u instanceof Student && u.getId() != null && u.getId().trim().equalsIgnoreCase(targetId)) {
                Student s = (Student) u;
                s.setName(newName.trim());
                s.setLevel(newLevel);
                FileManager.saveData(fm);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(FileManager fm, String id) {
        if (fm == null || fm.users == null || id == null || id.trim().isEmpty()) {
            return false;
        }

        String targetId = id.trim();
        for (int i = 0; i < fm.users.size(); i++) {
            User u = fm.users.get(i);
            if (u instanceof Student && u.getId() != null && u.getId().trim().equalsIgnoreCase(targetId)) {
                fm.users.remove(i);
                FileManager.saveData(fm);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Student> listStudents(FileManager fm) {
        ArrayList<Student> students = new ArrayList<>();
        if (fm == null || fm.users == null) {
            return students;
        }

        for (User u : fm.users) {
            if (u instanceof Student) {
                students.add((Student) u);
            }
        }
        return students;
    }

    public Student searchStudent(FileManager fm, String keyword) {
        if (fm == null || fm.users == null || keyword == null || keyword.trim().isEmpty()) {
            return null;
        }

        for (User u : fm.users) {
            if (u instanceof Student) {
                if (u.getId() != null && u.getId().trim().equalsIgnoreCase(keyword.trim())
                        || u.getName() != null && u.getName().toLowerCase().contains(keyword.trim().toLowerCase())) {
                    return (Student) u;
                }
            }
        }
        return null;
    }

    public String generateStudentReport(FileManager fm, String filterType, String value) {
        // TODO (John Adel): Filter students by "LEVEL", "DEPT", or "PROGRAM" matching
        // value
        return null;
    }

    // ===================== Mostafa Mahmoud: Departments & Courses (Modules 1.b &
    // 1.c) =====================
    public boolean manageDepartment(FileManager fm, Department d) {
        // TODO (Mostafa Mahmoud): Check duplicate deptId in fm.departments, add d, and
        // FileManager.saveData(fm)
        return false;
    }

    public boolean addCourse(FileManager fm, Course c) {
        // TODO (Mostafa Mahmoud): Check duplicate courseCode in fm.courses, add c, and
        // FileManager.saveData(fm)
        return false;
    }

    public boolean deleteCourse(FileManager fm, Course c) {
        // TODO (Mostafa Mahmoud): Find Course by courseCode in fm.courses, Check That
        // getRegistration().isEmpty(),remove it, and FileManager.saveData(fm)
        return false;
    }

    public boolean updateCourse(FileManager fm, String code, String newTitle, int newCapacity) {
        // TODO (Mostafa Mahmoud): Find course by code in fm.courses, update title &
        // capacity, and FileManager.saveData(fm)
        return false;
    }

    public ArrayList<Course> listCourses(FileManager fm) {
        // TODO (Mostafa Mahmoud): Loop over fm.courses and list all courses
        return null;
    }

    public Course searchCourse(FileManager fm, String code) {
        // TODO (Mostafa Mahmoud): Find course by code in fm.courses and return it (or
        // null)
        return null;
    }

    // ===================== John Yasser: Course Registration (Modules 2.a & 2.b)
    // =====================
    public boolean registerStudent(FileManager fm, Student s, Course c) {
        // TODO (John Yasser):
        if (fm == null || c == null || s == null
                || c.getCourseCode() == null || c.getCourseCode().trim().isEmpty()
                || fm.registrations == null || s.getRegistrations() == null || c.getRegistrations() == null) {
            return false;
        }
        if (s.getRegistrations() != null) {
            for (Registration r : s.getRegistrations()) {
                if (r != null && r.getCourse() != null
                        && r.getCourse().getCourseCode().trim().equalsIgnoreCase(c.getCourseCode().trim())) {
                    return false;
                }
            }
        }
        if (!c.checkCapacity() || !c.checkPrerequisites(s))
            return false;
        Registration atran = new Registration(s, c);
        fm.registrations.add(atran);
        s.getRegistrations().add(atran);
        c.getRegistrations().add(atran);
        FileManager.saveData(fm);
        return true;
    }

    public boolean removeCourseFromStudent(FileManager fm, Student s, Course c) {
        if (fm == null || c == null || s == null
                || c.getCourseCode() == null || c.getCourseCode().trim().isEmpty()
                || fm.registrations == null || s.getRegistrations() == null || c.getRegistrations() == null) {
            return false;
        }

        Registration targetReg = null;
        String targetCode = c.getCourseCode().trim();

        for (Registration r : s.getRegistrations()) {
            if (r != null && r.getCourse() != null && r.getCourse().getCourseCode() != null
                    && r.getCourse().getCourseCode().trim().equalsIgnoreCase(targetCode)) {
                targetReg = r;
                break;
            }
        }

        if (targetReg == null) {
            return false;
        }

        fm.registrations.remove(targetReg);
        s.getRegistrations().remove(targetReg);
        c.getRegistrations().remove(targetReg);

        FileManager.saveData(fm);
        return true;
    }

    // ---------------------Getters & Overrides---------------------//
    @Override
    public String getFullDetails() {
        return "Role: Admin\n"
                + "ID: " + getId() + "\n"
                + "Name: " + getName() + "\n"
                + "Email: " + getEmail();
    }
}
