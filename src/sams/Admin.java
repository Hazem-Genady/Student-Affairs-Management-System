package sams;

import java.io.Serializable;
import java.util.ArrayList;

public class Admin extends User implements Serializable {

    // ---------------------Constructor---------------------//
    public Admin(String id, String name, String email, String password) {
        super(id, name, email, password, "ADMIN");
    }

    // ===================== John Adel: Student Management (Modules 1.a & 4.a) =====================
    public boolean addStudent(FileManager fm, Student s) {
        if (fm == null || fm.users == null || s == null
                || s.getId() == null || s.getId().trim().isEmpty()
                || s.getName() == null || s.getName().trim().isEmpty()
                || s.getEmail() == null || !s.getEmail().trim().contains("@")
                || s.getLevel() < 1 || s.getLevel() > 6
                || s.getDepartment() == null || s.getProgram() == null) {
            return false;
        }

        String newId = s.getId().trim();
        String newEmail = s.getEmail().trim();
        for (User u : fm.users) {
            if (u == null) {
                continue;
            }
            if (u.getId() != null && u.getId().trim().equalsIgnoreCase(newId)) {
                return false;
            }
            if (u.getEmail() != null && u.getEmail().trim().equalsIgnoreCase(newEmail)) {
                return false;
            }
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
                Student targetStudent = (Student) u;

                // Clean up all registrations of this student to prevent ghost records
                if (targetStudent.getRegistrations() != null) {
                    for (Registration r : targetStudent.getRegistrations()) {
                        if (r != null) {
                            if (fm.registrations != null) {
                                fm.registrations.remove(r);
                            }
                            if (r.getCourse() != null && r.getCourse().getRegistrations() != null) {
                                r.getCourse().getRegistrations().remove(r);
                            }
                        }
                    }
                    targetStudent.getRegistrations().clear();
                }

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

        String key = keyword.trim();
        for (User u : fm.users) {
            if (u instanceof Student) {
                if ((u.getId() != null && u.getId().trim().equalsIgnoreCase(key))
                        || (u.getName() != null && u.getName().toLowerCase().contains(key.toLowerCase()))) {
                    return (Student) u;
                }
            }
        }
        return null;
    }

    public String generateStudentReport(FileManager fm, String filterType, String value) {
        if (fm == null || fm.users == null) {
            return "Error: System data is unavailable.";
        }
        if (filterType == null || filterType.trim().isEmpty()) {
            return "Error: Filter type is required.";
        }

        String type = filterType.trim().toUpperCase();
        String val = (value == null) ? "" : value.trim();

        if (!type.equals("ALL") && val.isEmpty()) {
            return "Error: Filter value is required for " + type + ".";
        }

        int targetLevel = -1;
        if (type.equals("LEVEL")) {
            try {
                targetLevel = Integer.parseInt(val);
            } catch (NumberFormatException e) {
                return "Error: Level must be a valid integer.";
            }
            if (targetLevel < 1 || targetLevel > 6) {
                return "Error: Level must be between 1 and 6.";
            }
        } else if (!type.equals("ALL") && !type.equals("DEPT") && !type.equals("PROGRAM")) {
            return "Error: Invalid filter type. Use ALL, LEVEL, DEPT, or PROGRAM.";
        }

        StringBuilder report = new StringBuilder();
        report.append("=== STUDENT REPORT (Filter: ").append(type);
        if (!type.equals("ALL")) {
            report.append(" = ").append(val);
        }
        report.append(") ===\n\n");

        int count = 0;
        for (User u : fm.users) {
            if (!(u instanceof Student)) {
                continue;
            }
            Student s = (Student) u;
            boolean matches = false;

            switch (type) {
                case "ALL":
                    matches = true;
                    break;
                case "LEVEL":
                    matches = (s.getLevel() == targetLevel);
                    break;
                case "DEPT":
                    if (s.getDepartment() != null) {
                        String dId = s.getDepartment().getDeptId();
                        String dName = s.getDepartment().getDeptName();
                        matches = (dId != null && dId.trim().equalsIgnoreCase(val))
                                || (dName != null && dName.trim().equalsIgnoreCase(val));
                    }
                    break;
                case "PROGRAM":
                    if (s.getProgram() != null) {
                        String pId = s.getProgram().getProgramId();
                        String pName = s.getProgram().getProgramName();
                        matches = (pId != null && pId.trim().equalsIgnoreCase(val))
                                || (pName != null && pName.trim().equalsIgnoreCase(val));
                    }
                    break;
            }

            if (matches) {
                count++;
                String deptName = (s.getDepartment() != null) ? s.getDepartment().getDeptName() : "N/A";
                String progName = (s.getProgram() != null) ? s.getProgram().getProgramName() : "N/A";
                int courseCount = (s.getRegistrations() != null) ? s.getRegistrations().size() : 0;

                report.append("ID: ").append(s.getId())
                      .append(" | Name: ").append(s.getName())
                      .append(" | Level: ").append(s.getLevel())
                      .append(" | Dept: ").append(deptName)
                      .append(" | Program: ").append(progName)
                      .append(" | Courses: ").append(courseCount)
                      .append("\n");
            }
        }

        if (count == 0) {
            report.append("No students found matching the selected criteria.\n");
        }
        report.append("\nTotal Students: ").append(count);
        return report.toString();
    }

    // ===================== Mostafa Mahmoud: Departments & Courses (Modules 1.b & 2.a) =====================
    public boolean manageDepartment(FileManager fm, Department d) {
        if (fm == null || fm.departments == null || d == null
                || d.getDeptId() == null || d.getDeptId().trim().isEmpty()
                || d.getDeptName() == null || d.getDeptName().trim().isEmpty()) {
            return false;
        }
        String newId = d.getDeptId().trim();
        String newName = d.getDeptName().trim();
        for (Department dept : fm.departments) {
            if (dept == null) {
                continue;
            }
            if ((dept.getDeptId() != null && dept.getDeptId().trim().equalsIgnoreCase(newId))
                    || (dept.getDeptName() != null && dept.getDeptName().trim().equalsIgnoreCase(newName))) {
                return false;
            }
        }
        fm.departments.add(d);
        FileManager.saveData(fm);
        return true;
    }

    public boolean addCourse(FileManager fm, Course c) {
        if (fm == null || fm.courses == null || c == null
                || c.getCourseCode() == null || c.getCourseCode().trim().isEmpty()
                || c.getCourseTitle() == null || c.getCourseTitle().trim().isEmpty()
                || c.getCourseCapacity() <= 0) {
            return false;
        }
        for (Course course : fm.courses) {
            if (course != null && course.getCourseCode() != null
                    && course.getCourseCode().trim().equalsIgnoreCase(c.getCourseCode().trim())) {
                return false;
            }
        }
        fm.courses.add(c);
        FileManager.saveData(fm);
        return true;
    }

    public boolean deleteCourse(FileManager fm, Course c) {
        if (fm == null || fm.courses == null || c == null
                || c.getCourseCode() == null || c.getCourseCode().trim().isEmpty()) {
            return false;
        }
        Course target = null;
        for (Course course : fm.courses) {
            if (course != null && course.getCourseCode() != null
                    && course.getCourseCode().trim().equalsIgnoreCase(c.getCourseCode().trim())) {
                target = course;
                break;
            }
        }
        if (target == null) {
            return false;
        }
        if (target.getRegistrations() != null && !target.getRegistrations().isEmpty()) {
            return false;
        }
        fm.courses.remove(target);
        FileManager.saveData(fm);
        return true;
    }

    public boolean updateCourse(FileManager fm, String code, String newTitle, int newCapacity) {
        if (fm == null || fm.courses == null || code == null || code.trim().isEmpty()
                || newTitle == null || newTitle.trim().isEmpty() || newCapacity <= 0) {
            return false;
        }
        for (Course course : fm.courses) {
            if (course != null && course.getCourseCode() != null
                    && course.getCourseCode().trim().equalsIgnoreCase(code.trim())) {
                if (course.getRegistrations() != null && newCapacity < course.getRegistrations().size()) {
                    return false;
                }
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
        if (fm == null || fm.courses == null || code == null || code.trim().isEmpty()) {
            return null;
        }
        for (Course course : fm.courses) {
            if (course != null && course.getCourseCode() != null
                    && course.getCourseCode().trim().equalsIgnoreCase(code.trim())) {
                return course;
            }
        }
        return null;
    }

    // ===================== John Yasser: Course Registration (Modules 2.a & 2.b) =====================
    public boolean registerStudent(FileManager fm, Student s, Course c) {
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
        if (!c.checkCapacity() || !c.checkPrerequisites(s)) {
            return false;
        }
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
