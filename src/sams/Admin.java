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
