package sams;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class AdminFrame extends JFrame {

    private final FileManager fm;
    private final Admin admin;

    // Tab 1: Students
    private DefaultTableModel studentsModel;
    private JTable studentsTable;
    private JTextField studentSearchField;
    private final ArrayList<Student> shownStudents = new ArrayList<>();

    // Tab 2: Departments & Programs
    private DefaultTableModel departmentsModel;
    private JTable departmentsTable;
    private JComboBox<Department> deptManageBox;
    private final ArrayList<Department> shownRowDepts = new ArrayList<>();
    private final ArrayList<Program> shownRowPrograms = new ArrayList<>();

    // Tab 3: Courses & Prerequisites
    private DefaultTableModel coursesModel;
    private JTable coursesTable;
    private JTextField courseSearchField;
    private final ArrayList<Course> shownCourses = new ArrayList<>();

    // Tab 4: Registrations
    private JComboBox<Student> studentBox;
    private JComboBox<Course> courseBox;
    private DefaultTableModel registrationsModel;
    private JTable registrationsTable;

    // Tab 5: Reports
    private JComboBox<String> reportFilterBox;
    private JComboBox<String> reportValueBox;
    private JTextArea studentReportArea;

    private JLabel statusLabel;

    public AdminFrame(FileManager fm, Admin admin) {
        this.fm = fm;
        this.admin = admin;

        initComponents();

        setTitle("SAMS - Admin - " + admin.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setResizable(false);
        setLocationRelativeTo(null);
        refreshAll();
        setVisible(true);
    }

    private void initComponents() {
        setLayout(null);

        studentsModel = readOnlyModel(new Object[]{"ID", "Name", "Email", "Level", "Department"});
        studentsTable = new JTable(studentsModel);
        studentSearchField = new JTextField();

        departmentsModel = readOnlyModel(new Object[]{"Dept ID", "Dept Name", "Program ID", "Program Name"});
        departmentsTable = new JTable(departmentsModel);
        deptManageBox = new JComboBox<>();

        coursesModel = readOnlyModel(new Object[]{"Code", "Title", "Capacity", "Enrolled", "Prerequisites"});
        coursesTable = new JTable(coursesModel);
        courseSearchField = new JTextField();

        studentBox = new JComboBox<>();
        courseBox = new JComboBox<>();
        registrationsModel = readOnlyModel(new Object[]{"Student", "Course", "Grade"});
        registrationsTable = new JTable(registrationsModel);

        reportFilterBox = new JComboBox<>(new String[]{"ALL", "LEVEL", "DEPT", "PROGRAM"});
        reportValueBox = new JComboBox<>();
        studentReportArea = new JTextArea();

        statusLabel = new JLabel(" ");
        statusLabel.setBounds(10, 525, 870, 25);
        add(statusLabel);

        // ==================== TAB 1: STUDENTS ====================
        JPanel studentsPanel = new JPanel();
        studentsPanel.setLayout(null);

        JButton addStudentButton = new JButton("Add Student");
        addStudentButton.setBounds(10, 10, 130, 30);
        addStudentButton.addActionListener(e -> addStudent());
        studentsPanel.add(addStudentButton);

        JButton editStudentButton = new JButton("Edit Student");
        editStudentButton.setBounds(148, 10, 130, 30);
        editStudentButton.addActionListener(e -> editStudent());
        studentsPanel.add(editStudentButton);

        JButton deleteStudentButton = new JButton("Delete Student");
        deleteStudentButton.setBounds(286, 10, 150, 30);
        deleteStudentButton.addActionListener(e -> deleteStudent());
        studentsPanel.add(deleteStudentButton);

        JButton refreshStudentsButton = new JButton("Refresh");
        refreshStudentsButton.setBounds(444, 10, 97, 30);
        refreshStudentsButton.addActionListener(e -> refreshStudents());
        studentsPanel.add(refreshStudentsButton);

        JLabel studentSearchLabel = new JLabel("Search:");
        studentSearchLabel.setBounds(10, 52, 54, 25);
        studentsPanel.add(studentSearchLabel);

        studentSearchField.setBounds(72, 49, 180, 28);
        studentsPanel.add(studentSearchField);

        JButton searchStudentButton = new JButton("Search");
        searchStudentButton.setBounds(260, 47, 91, 30);
        searchStudentButton.addActionListener(e -> searchStudent());
        studentsPanel.add(searchStudentButton);

        JScrollPane studentsScroll = new JScrollPane(studentsTable);
        studentsScroll.setBounds(10, 88, 845, 375);
        studentsPanel.add(studentsScroll);

        // ==================== TAB 2: DEPARTMENTS & PROGRAMS ====================
        JPanel departmentsPanel = new JPanel();
        departmentsPanel.setLayout(null);

        JButton addDeptButton = new JButton("Add Department");
        addDeptButton.setBounds(10, 10, 145, 30);
        addDeptButton.addActionListener(e -> addDepartment());
        departmentsPanel.add(addDeptButton);

        JLabel deptSelectLabel = new JLabel("Department:");
        deptSelectLabel.setBounds(170, 13, 82, 25);
        departmentsPanel.add(deptSelectLabel);

        deptManageBox.setBounds(255, 11, 220, 28);
        departmentsPanel.add(deptManageBox);

        JButton addProgramButton = new JButton("Add Program");
        addProgramButton.setBounds(485, 10, 135, 30);
        addProgramButton.addActionListener(e -> addProgram());
        departmentsPanel.add(addProgramButton);

        JButton removeProgramButton = new JButton("Remove Program");
        removeProgramButton.setBounds(628, 10, 155, 30);
        removeProgramButton.addActionListener(e -> removeProgram());
        departmentsPanel.add(removeProgramButton);

        JScrollPane departmentsScroll = new JScrollPane(departmentsTable);
        departmentsScroll.setBounds(10, 55, 845, 405);
        departmentsPanel.add(departmentsScroll);

        // ==================== TAB 3: COURSES & PREREQUISITES ====================
        JPanel coursesPanel = new JPanel();
        coursesPanel.setLayout(null);

        JButton addCourseButton = new JButton("Add Course");
        addCourseButton.setBounds(10, 10, 130, 30);
        addCourseButton.addActionListener(e -> addCourse());
        coursesPanel.add(addCourseButton);

        JButton editCourseButton = new JButton("Edit Course");
        editCourseButton.setBounds(148, 10, 130, 30);
        editCourseButton.addActionListener(e -> editCourse());
        coursesPanel.add(editCourseButton);

        JButton deleteCourseButton = new JButton("Delete Course");
        deleteCourseButton.setBounds(286, 10, 150, 30);
        deleteCourseButton.addActionListener(e -> deleteCourse());
        coursesPanel.add(deleteCourseButton);

        JButton addPrereqButton = new JButton("Add Prerequisite");
        addPrereqButton.setBounds(444, 10, 155, 30);
        addPrereqButton.addActionListener(e -> addPrerequisite());
        coursesPanel.add(addPrereqButton);

        JButton refreshCoursesButton = new JButton("Refresh");
        refreshCoursesButton.setBounds(607, 10, 97, 30);
        refreshCoursesButton.addActionListener(e -> refreshCourses());
        coursesPanel.add(refreshCoursesButton);

        JLabel courseSearchLabel = new JLabel("Search:");
        courseSearchLabel.setBounds(10, 52, 54, 25);
        coursesPanel.add(courseSearchLabel);

        courseSearchField.setBounds(72, 49, 180, 28);
        coursesPanel.add(courseSearchField);

        JButton searchCourseButton = new JButton("Search");
        searchCourseButton.setBounds(260, 47, 91, 30);
        searchCourseButton.addActionListener(e -> searchCourse());
        coursesPanel.add(searchCourseButton);

        JScrollPane coursesScroll = new JScrollPane(coursesTable);
        coursesScroll.setBounds(10, 88, 845, 375);
        coursesPanel.add(coursesScroll);

        // ==================== TAB 4: REGISTRATIONS ====================
        JPanel registrationsPanel = new JPanel();
        registrationsPanel.setLayout(null);

        JLabel studentLabel = new JLabel("Student:");
        studentLabel.setBounds(10, 15, 62, 25);
        registrationsPanel.add(studentLabel);

        studentBox.setBounds(76, 12, 200, 28);
        registrationsPanel.add(studentBox);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(286, 15, 55, 25);
        registrationsPanel.add(courseLabel);

        courseBox.setBounds(345, 12, 210, 28);
        registrationsPanel.add(courseBox);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(563, 10, 102, 30);
        registerButton.addActionListener(e -> register());
        registrationsPanel.add(registerButton);

        JButton removeButton = new JButton("Remove Course");
        removeButton.setBounds(673, 10, 151, 30);
        removeButton.addActionListener(e -> removeCourse());
        registrationsPanel.add(removeButton);

        JScrollPane registrationsScroll = new JScrollPane(registrationsTable);
        registrationsScroll.setBounds(10, 55, 845, 405);
        registrationsPanel.add(registrationsScroll);

        // ==================== TAB 5: REPORTS ====================
        JPanel reportsPanel = new JPanel();
        reportsPanel.setLayout(null);

        JLabel filterByLabel = new JLabel("Filter By:");
        filterByLabel.setBounds(10, 15, 65, 25);
        reportsPanel.add(filterByLabel);

        reportFilterBox.setBounds(80, 12, 130, 28);
        reportFilterBox.addActionListener(e -> refreshReportValues());
        reportsPanel.add(reportFilterBox);

        JLabel filterValLabel = new JLabel("Value:");
        filterValLabel.setBounds(225, 15, 48, 25);
        reportsPanel.add(filterValLabel);

        reportValueBox.setBounds(278, 12, 230, 28);
        reportsPanel.add(reportValueBox);

        JButton generateReportButton = new JButton("Generate Report");
        generateReportButton.setBounds(520, 10, 155, 30);
        generateReportButton.addActionListener(e -> generateReport());
        reportsPanel.add(generateReportButton);

        studentReportArea.setEditable(false);
        studentReportArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane reportScroll = new JScrollPane(studentReportArea);
        reportScroll.setBounds(10, 55, 845, 405);
        reportsPanel.add(reportScroll);

        // ==================== TABS & MENU ====================
        JTabbedPane tabs = new JTabbedPane();
        tabs.setBounds(10, 10, 875, 505);
        tabs.addTab("Students", studentsPanel);
        tabs.addTab("Departments", departmentsPanel);
        tabs.addTab("Courses", coursesPanel);
        tabs.addTab("Registrations", registrationsPanel);
        tabs.addTab("Reports", reportsPanel);
        tabs.addChangeListener(e -> refreshAll());
        add(tabs);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(e -> logout());
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(logoutItem);
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void logout() {
        dispose();
        new LoginFrame(fm);
    }

    private void refreshAll() {
        refreshStudents();
        refreshDepartments();
        refreshDeptManageBox();
        refreshCourses();
        refreshRegistrations();
        refreshStudentBox();
        refreshCourseBox();
        refreshReportValues();
    }

    private void setStatus(String text) {
        statusLabel.setText(text);
    }

    // ==================== STUDENTS METHODS ====================
    private void refreshStudents() {
        studentsModel.setRowCount(0);
        shownStudents.clear();
        for (Student student : admin.listStudents(fm)) {
            shownStudents.add(student);
            studentsModel.addRow(new Object[]{
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getLevel(),
                departmentName(student)
            });
        }
    }

    private String departmentName(Student student) {
        if (student.getDepartment() == null) {
            return "-";
        }
        return student.getDepartment().getDeptName();
    }

    private Student selectedStudent() {
        int row = studentsTable.getSelectedRow();
        if (row < 0 || row >= shownStudents.size()) {
            return null;
        }
        return shownStudents.get(row);
    }

    private void addStudent() {
        if (fm.departments.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "There is no department, and a Student needs a Department and a Program.",
                    "Add Student", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JComboBox<Integer> levelBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5, 6});
        JComboBox<Department> departmentBox = new JComboBox<>();
        JComboBox<Program> programBox = new JComboBox<>();
        for (Department department : fm.departments) {
            departmentBox.addItem(department);
        }
        fillPrograms(programBox, (Department) departmentBox.getSelectedItem());
        departmentBox.addActionListener(e -> fillPrograms(programBox, (Department) departmentBox.getSelectedItem()));

        JPanel form = form(
                new String[]{"ID:", "Name:", "Email:", "Password:", "Level:", "Department:", "Program:"},
                new Component[]{idField, nameField, emailField, passwordField, levelBox, departmentBox, programBox});

        if (JOptionPane.showConfirmDialog(this, form, "Add Student",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        String rawPassword = new String(passwordField.getPassword());
        if (rawPassword.trim().isEmpty()) {
            setStatus("Nothing added: password cannot be empty.");
            return;
        }

        Department department = (Department) departmentBox.getSelectedItem();
        Program program = (Program) programBox.getSelectedItem();
        if (department == null || program == null) {
            setStatus("Nothing added: pick a department and a program.");
            return;
        }

        Student student = new Student(
                idField.getText().trim(),
                nameField.getText().trim(),
                emailField.getText().trim(),
                rawPassword,
                (Integer) levelBox.getSelectedItem(),
                department,
                program);

        if (admin.addStudent(fm, student)) {
            setStatus("Added student " + student.getId() + ".");
            refreshAll();
        } else {
            setStatus("Nothing added: duplicate ID/email, invalid email, or an empty field.");
        }
    }

    private void editStudent() {
        Student student = selectedStudent();
        if (student == null) {
            setStatus("Select a student in the table first.");
            return;
        }

        JTextField nameField = new JTextField(student.getName());
        JComboBox<Integer> levelBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5, 6});
        levelBox.setSelectedItem(student.getLevel());

        JPanel form = form(new String[]{"ID:", "Name:", "Level:"},
                new Component[]{new JLabel(student.getId()), nameField, levelBox});
        JPanel content = new JPanel(new BorderLayout(0, 8));
        content.add(new JLabel("updateStudent() changes the name and the level only."), BorderLayout.NORTH);
        content.add(form, BorderLayout.CENTER);

        if (JOptionPane.showConfirmDialog(this, content, "Edit Student",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        if (admin.updateStudent(fm, student.getId(), nameField.getText(), (Integer) levelBox.getSelectedItem())) {
            setStatus("Updated student " + student.getId() + ".");
            refreshAll();
        } else {
            setStatus("Nothing updated: the name or the level is not valid.");
        }
    }

    private void deleteStudent() {
        Student student = selectedStudent();
        if (student == null) {
            setStatus("Select a student in the table first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete student " + student.getId() + " - " + student.getName() + "?",
                "Delete Student", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        if (admin.deleteStudent(fm, student.getId())) {
            setStatus("Deleted student " + student.getId() + ".");
            refreshAll();
        } else {
            setStatus("Nothing deleted: no student has that ID.");
        }
    }

    private void searchStudent() {
        Student student = admin.searchStudent(fm, studentSearchField.getText());
        if (student == null) {
            setStatus("No student matches that ID or name.");
            return;
        }
        selectStudentRow(student.getId());
        setStatus("Found " + student.getId() + " - " + student.getName() + ".");
    }

    private void selectStudentRow(String id) {
        for (int i = 0; i < shownStudents.size(); i++) {
            if (shownStudents.get(i).getId().equalsIgnoreCase(id)) {
                studentsTable.setRowSelectionInterval(i, i);
                studentsTable.scrollRectToVisible(studentsTable.getCellRect(i, 0, true));
                return;
            }
        }
    }

    private void fillPrograms(JComboBox<Program> box, Department department) {
        box.removeAllItems();
        if (department == null) {
            return;
        }
        for (Program program : department.getPrograms()) {
            box.addItem(program);
        }
    }

    // ==================== DEPARTMENTS & PROGRAMS METHODS ====================
    private void refreshDepartments() {
        departmentsModel.setRowCount(0);
        shownRowDepts.clear();
        shownRowPrograms.clear();
        for (Department dept : fm.departments) {
            if (dept == null) {
                continue;
            }
            if (dept.getPrograms() == null || dept.getPrograms().isEmpty()) {
                shownRowDepts.add(dept);
                shownRowPrograms.add(null);
                departmentsModel.addRow(new Object[]{
                    dept.getDeptId(),
                    dept.getDeptName(),
                    "-",
                    "-"
                });
            } else {
                for (Program prog : dept.getPrograms()) {
                    shownRowDepts.add(dept);
                    shownRowPrograms.add(prog);
                    departmentsModel.addRow(new Object[]{
                        dept.getDeptId(),
                        dept.getDeptName(),
                        prog.getProgramId(),
                        prog.getProgramName()
                    });
                }
            }
        }
    }

    private void refreshDeptManageBox() {
        Department selected = (Department) deptManageBox.getSelectedItem();
        deptManageBox.removeAllItems();
        for (Department dept : fm.departments) {
            deptManageBox.addItem(dept);
        }
        if (selected != null) {
            deptManageBox.setSelectedItem(selected);
        }
    }

    private void addDepartment() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JPanel form = form(new String[]{"Dept ID:", "Dept Name:"}, new Component[]{idField, nameField});

        if (JOptionPane.showConfirmDialog(this, form, "Add Department",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        Department dept = new Department(idField.getText().trim(), nameField.getText().trim());
        if (admin.manageDepartment(fm, dept)) {
            setStatus("Added department " + dept.getDeptName() + ".");
            refreshAll();
        } else {
            setStatus("Nothing added: duplicate department ID/name or empty field.");
        }
    }

    private void addProgram() {
        Department dept = (Department) deptManageBox.getSelectedItem();
        if (dept == null) {
            setStatus("Select a department first.");
            return;
        }

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JPanel form = form(
                new String[]{"Department:", "Program ID:", "Program Name:"},
                new Component[]{new JLabel(dept.getDeptName()), idField, nameField});

        if (JOptionPane.showConfirmDialog(this, form, "Add Program",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        Program prog = new Program(idField.getText().trim(), nameField.getText().trim());
        if (dept.addProgram(prog)) {
            FileManager.saveData(fm);
            setStatus("Added program " + prog.getProgramName() + " to " + dept.getDeptName() + ".");
            refreshAll();
        } else {
            setStatus("Nothing added: duplicate program ID/name or empty field.");
        }
    }

    private void removeProgram() {
        int row = departmentsTable.getSelectedRow();
        if (row < 0 || row >= shownRowDepts.size()) {
            setStatus("Select a program row in the table first.");
            return;
        }
        Department dept = shownRowDepts.get(row);
        Program prog = shownRowPrograms.get(row);
        if (dept == null || prog == null) {
            setStatus("Selected department has no program to remove.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Remove program " + prog.getProgramName() + " from " + dept.getDeptName() + "?",
                "Remove Program", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        if (dept.removeProgram(prog.getProgramId())) {
            FileManager.saveData(fm);
            setStatus("Removed program " + prog.getProgramName() + ".");
            refreshAll();
        } else {
            setStatus("Nothing removed: program not found.");
        }
    }

    // ==================== COURSES & PREREQUISITES METHODS ====================
    private void refreshCourses() {
        coursesModel.setRowCount(0);
        shownCourses.clear();
        for (Course course : admin.listCourses(fm)) {
            shownCourses.add(course);
            coursesModel.addRow(new Object[]{
                course.getCourseCode(),
                course.getCourseTitle(),
                course.getCourseCapacity(),
                course.getRegistrations().size(),
                prerequisitesText(course)
            });
        }
    }

    private String prerequisitesText(Course course) {
        if (course.getPrerequisites() == null || course.getPrerequisites().isEmpty()) {
            return "None";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < course.getPrerequisites().size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(course.getPrerequisites().get(i).getCourseCode());
        }
        return sb.toString();
    }

    private Course selectedCourse() {
        int row = coursesTable.getSelectedRow();
        if (row < 0 || row >= shownCourses.size()) {
            return null;
        }
        return shownCourses.get(row);
    }

    private void addCourse() {
        JTextField codeField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField capacityField = new JTextField();

        JPanel form = form(new String[]{"Code:", "Title:", "Capacity:"},
                new Component[]{codeField, titleField, capacityField});

        if (JOptionPane.showConfirmDialog(this, form, "Add Course",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        int capacity;
        try {
            capacity = Integer.parseInt(capacityField.getText().trim());
        } catch (NumberFormatException ex) {
            setStatus("Nothing added: the capacity must be a whole number.");
            return;
        }

        Course course = new Course(codeField.getText().trim(), titleField.getText().trim(), capacity);
        if (admin.addCourse(fm, course)) {
            setStatus("Added course " + course.getCourseCode() + ".");
            refreshAll();
        } else {
            setStatus("Nothing added: the code is already used, or a field is empty, or capacity <= 0.");
        }
    }

    private void editCourse() {
        Course course = selectedCourse();
        if (course == null) {
            setStatus("Select a course in the table first.");
            return;
        }

        JTextField titleField = new JTextField(course.getCourseTitle());
        JTextField capacityField = new JTextField(String.valueOf(course.getCourseCapacity()));

        JPanel form = form(new String[]{"Code:", "Title:", "Capacity:"},
                new Component[]{new JLabel(course.getCourseCode()), titleField, capacityField});
        JPanel content = new JPanel(new BorderLayout(0, 8));
        content.add(new JLabel("updateCourse() changes the title and the capacity only."), BorderLayout.NORTH);
        content.add(form, BorderLayout.CENTER);

        if (JOptionPane.showConfirmDialog(this, content, "Edit Course",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        int capacity;
        try {
            capacity = Integer.parseInt(capacityField.getText().trim());
        } catch (NumberFormatException ex) {
            setStatus("Nothing updated: the capacity must be a whole number.");
            return;
        }

        if (admin.updateCourse(fm, course.getCourseCode(), titleField.getText(), capacity)) {
            setStatus("Updated course " + course.getCourseCode() + ".");
            refreshAll();
        } else {
            setStatus("Nothing updated: empty title or capacity less than enrolled students.");
        }
    }

    private void deleteCourse() {
        Course course = selectedCourse();
        if (course == null) {
            setStatus("Select a course in the table first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete course " + course.getCourseCode() + " - " + course.getCourseTitle() + "?",
                "Delete Course", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        if (admin.deleteCourse(fm, course)) {
            setStatus("Deleted course " + course.getCourseCode() + ".");
            refreshAll();
        } else {
            setStatus("Nothing deleted: the course still has registrations.");
        }
    }

    private void addPrerequisite() {
        ArrayList<Course> courses = admin.listCourses(fm);
        if (courses.size() < 2) {
            setStatus("Need at least 2 courses to link a prerequisite.");
            return;
        }

        JComboBox<Course> targetBox = new JComboBox<>();
        JComboBox<Course> prereqBox = new JComboBox<>();
        for (Course c : courses) {
            targetBox.addItem(c);
            prereqBox.addItem(c);
        }

        Course preselected = selectedCourse();
        if (preselected != null) {
            targetBox.setSelectedItem(preselected);
        }

        JPanel form = form(
                new String[]{"Target Course:", "Required Prerequisite:"},
                new Component[]{targetBox, prereqBox});

        if (JOptionPane.showConfirmDialog(this, form, "Add Prerequisite",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        Course target = (Course) targetBox.getSelectedItem();
        Course prereq = (Course) prereqBox.getSelectedItem();
        if (target == null || prereq == null) {
            return;
        }

        if (target.addPrerequisite(prereq)) {
            FileManager.saveData(fm);
            setStatus("Added " + prereq.getCourseCode() + " as prerequisite for " + target.getCourseCode() + ".");
            refreshCourses();
        } else {
            setStatus("Not added: same course, already a prerequisite, or circular dependency.");
        }
    }

    private void searchCourse() {
        Course course = admin.searchCourse(fm, courseSearchField.getText());
        if (course == null) {
            setStatus("No course has that code.");
            return;
        }
        selectCourseRow(course.getCourseCode());
        setStatus("Found " + course.getCourseCode() + " - " + course.getCourseTitle() + ".");
    }

    private void selectCourseRow(String code) {
        for (int i = 0; i < shownCourses.size(); i++) {
            if (shownCourses.get(i).getCourseCode().equalsIgnoreCase(code)) {
                coursesTable.setRowSelectionInterval(i, i);
                coursesTable.scrollRectToVisible(coursesTable.getCellRect(i, 0, true));
                return;
            }
        }
    }

    // ==================== REGISTRATIONS METHODS ====================
    private void refreshStudentBox() {
        studentBox.removeAllItems();
        for (Student student : admin.listStudents(fm)) {
            studentBox.addItem(student);
        }
    }

    private void refreshCourseBox() {
        courseBox.removeAllItems();
        for (Course course : admin.listCourses(fm)) {
            courseBox.addItem(course);
        }
    }

    private void refreshRegistrations() {
        registrationsModel.setRowCount(0);
        for (Registration registration : fm.registrations) {
            if (registration == null) {
                continue;
            }
            registrationsModel.addRow(new Object[]{
                registration.getStudent() == null ? "-" : registration.getStudent().toString(),
                registration.getCourse() == null ? "-" : registration.getCourse().toString(),
                gradeText(registration.getGrade())
            });
        }
    }

    private String gradeText(double grade) {
        if (grade < 0) {
            return "Not graded";
        }
        return String.valueOf(grade);
    }

    private void register() {
        Student student = (Student) studentBox.getSelectedItem();
        Course course = (Course) courseBox.getSelectedItem();
        if (student == null || course == null) {
            setStatus("Pick a student and a course first.");
            return;
        }

        if (admin.registerStudent(fm, student, course)) {
            setStatus("Registered " + student.getName() + " in " + course.getCourseCode() + ".");
        } else {
            setStatus("Not registered: " + whyNotRegistered(student, course));
        }
        refreshRegistrations();
        refreshCourses();
    }

    private String whyNotRegistered(Student student, Course course) {
        for (Registration registration : student.getRegistrations()) {
            if (registration.getCourse() != null
                    && registration.getCourse().getCourseCode().equalsIgnoreCase(course.getCourseCode())) {
                return "the student is already registered in this course.";
            }
        }
        if (!course.checkCapacity()) {
            return "the course is full (" + course.getCourseCapacity() + " places).";
        }
        if (!course.checkPrerequisites(student)) {
            return "the student has not passed the prerequisites.";
        }
        return "the domain method refused it.";
    }

    private void removeCourse() {
        Student student = (Student) studentBox.getSelectedItem();
        Course course = (Course) courseBox.getSelectedItem();
        if (student == null || course == null) {
            setStatus("Pick a student and a course first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Remove " + course.getCourseCode() + " from " + student.getName() + "?",
                "Remove Course", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        if (admin.removeCourseFromStudent(fm, student, course)) {
            setStatus("Removed " + course.getCourseCode() + " from " + student.getName() + ".");
        } else {
            setStatus("Not removed: the student is not registered in that course.");
        }
        refreshRegistrations();
        refreshCourses();
    }

    // ==================== REPORTS METHODS ====================
    private void refreshReportValues() {
        String filter = (String) reportFilterBox.getSelectedItem();
        reportValueBox.removeAllItems();
        if (filter == null || filter.equals("ALL")) {
            reportValueBox.addItem("-");
            reportValueBox.setEnabled(false);
            return;
        }

        reportValueBox.setEnabled(true);
        if (filter.equals("LEVEL")) {
            for (int lvl = 1; lvl <= 6; lvl++) {
                reportValueBox.addItem(String.valueOf(lvl));
            }
        } else if (filter.equals("DEPT")) {
            for (Department d : fm.departments) {
                if (d != null && d.getDeptName() != null) {
                    reportValueBox.addItem(d.getDeptName());
                }
            }
        } else if (filter.equals("PROGRAM")) {
            for (Department d : fm.departments) {
                if (d != null && d.getPrograms() != null) {
                    for (Program p : d.getPrograms()) {
                        if (p != null && p.getProgramName() != null) {
                            reportValueBox.addItem(p.getProgramName());
                        }
                    }
                }
            }
        }
    }

    private void generateReport() {
        String filter = (String) reportFilterBox.getSelectedItem();
        String value = (reportValueBox.getSelectedItem() != null)
                ? reportValueBox.getSelectedItem().toString()
                : "";
        if ("ALL".equals(filter)) {
            value = "";
        }

        String report = admin.generateStudentReport(fm, filter, value);
        studentReportArea.setText(report);
        studentReportArea.setCaretPosition(0);
        setStatus("Generated student report (" + filter + ").");
    }

    // ==================== HELPERS ====================
    private JPanel form(String[] labels, Component[] inputs) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
        for (int i = 0; i < labels.length; i++) {
            panel.add(new JLabel(labels[i]));
            panel.add(inputs[i]);
        }
        return panel;
    }

    private static DefaultTableModel readOnlyModel(Object[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }
}