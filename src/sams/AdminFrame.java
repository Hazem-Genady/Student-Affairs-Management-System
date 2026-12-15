package sams;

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

    private DefaultTableModel studentsModel;
    private JTable studentsTable;
    private JTextField studentSearchField;
    private final ArrayList<Student> shownStudents = new ArrayList<>();

    private DefaultTableModel coursesModel;
    private JTable coursesTable;
    private JTextField courseSearchField;
    private final ArrayList<Course> shownCourses = new ArrayList<>();

    private DefaultTableModel departmentsModel;
    private JTable departmentsTable;
    private JComboBox<Department> deptBox;
    private JComboBox<Program> deptProgramBox;
    private final ArrayList<Department> shownDepartments = new ArrayList<>();

    private JComboBox<String> reportTypeBox;
    private JComboBox<String> reportValueBox;
    private JTextArea reportArea;

    private JComboBox<Student> studentBox;
    private JComboBox<Course> courseBox;
    private DefaultTableModel registrationsModel;
    private JTable registrationsTable;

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

        coursesModel = readOnlyModel(new Object[]{"Code", "Title", "Capacity", "Enrolled", "Prerequisites"});
        coursesTable = new JTable(coursesModel);
        courseSearchField = new JTextField();

        departmentsModel = readOnlyModel(new Object[]{"ID", "Department", "Programs"});
        departmentsTable = new JTable(departmentsModel);
        deptBox = new JComboBox<>();
        deptProgramBox = new JComboBox<>();

        reportTypeBox = new JComboBox<>(new String[]{"ALL", "LEVEL", "DEPT", "PROGRAM"});
        reportValueBox = new JComboBox<>();
        reportArea = new JTextArea();

        studentBox = new JComboBox<>();
        courseBox = new JComboBox<>();
        registrationsModel = readOnlyModel(new Object[]{"Student", "Course", "Grade"});
        registrationsTable = new JTable(registrationsModel);

        statusLabel = new JLabel(" ");
        statusLabel.setBounds(10, 525, 870, 25);
        add(statusLabel);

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

        JPanel departmentsPanel = new JPanel();
        departmentsPanel.setLayout(null);

        JButton addDepartmentButton = new JButton("Add Department");
        addDepartmentButton.setBounds(10, 10, 150, 30);
        addDepartmentButton.addActionListener(e -> addDepartment());
        departmentsPanel.add(addDepartmentButton);

        JButton addProgramButton = new JButton("Add Program");
        addProgramButton.setBounds(168, 10, 130, 30);
        addProgramButton.addActionListener(e -> addProgram());
        departmentsPanel.add(addProgramButton);

        JButton removeProgramButton = new JButton("Remove Program");
        removeProgramButton.setBounds(306, 10, 165, 30);
        removeProgramButton.addActionListener(e -> removeProgram());
        departmentsPanel.add(removeProgramButton);

        JButton refreshDepartmentsButton = new JButton("Refresh");
        refreshDepartmentsButton.setBounds(479, 10, 97, 30);
        refreshDepartmentsButton.addActionListener(e -> refreshDepartments());
        departmentsPanel.add(refreshDepartmentsButton);

        JLabel departmentLabel = new JLabel("Department:");
        departmentLabel.setBounds(10, 52, 92, 25);
        departmentsPanel.add(departmentLabel);

        deptBox.setBounds(108, 49, 218, 28);
        deptBox.addActionListener(e -> fillDeptPrograms());
        departmentsPanel.add(deptBox);

        JLabel programLabel = new JLabel("Program:");
        programLabel.setBounds(340, 52, 70, 25);
        departmentsPanel.add(programLabel);

        deptProgramBox.setBounds(414, 49, 210, 28);
        departmentsPanel.add(deptProgramBox);

        JScrollPane departmentsScroll = new JScrollPane(departmentsTable);
        departmentsScroll.setBounds(10, 88, 845, 375);
        departmentsPanel.add(departmentsScroll);

        departmentsTable.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            Department department = selectedDepartment();
            if (department != null) {
                deptBox.setSelectedItem(department);
            }
        });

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

        JButton refreshCoursesButton = new JButton("Refresh");
        refreshCoursesButton.setBounds(444, 10, 97, 30);
        refreshCoursesButton.addActionListener(e -> refreshCourses());
        coursesPanel.add(refreshCoursesButton);

        JButton addPrerequisiteButton = new JButton("Add Prerequisite");
        addPrerequisiteButton.setBounds(549, 10, 170, 30);
        addPrerequisiteButton.addActionListener(e -> addPrerequisite());
        coursesPanel.add(addPrerequisiteButton);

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

        JPanel reportsPanel = new JPanel();
        reportsPanel.setLayout(null);

        JLabel filterLabel = new JLabel("Filter:");
        filterLabel.setBounds(10, 15, 50, 25);
        reportsPanel.add(filterLabel);

        reportTypeBox.setBounds(62, 12, 140, 28);
        reportTypeBox.addActionListener(e -> fillReportValues());
        reportsPanel.add(reportTypeBox);

        JLabel valueLabel = new JLabel("Value:");
        valueLabel.setBounds(214, 15, 50, 25);
        reportsPanel.add(valueLabel);

        reportValueBox.setBounds(266, 12, 220, 28);
        reportsPanel.add(reportValueBox);

        JButton generateButton = new JButton("Generate Report");
        generateButton.setBounds(498, 10, 160, 30);
        generateButton.addActionListener(e -> generateReport());
        reportsPanel.add(generateButton);

        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane reportScroll = new JScrollPane(reportArea);
        reportScroll.setBounds(10, 55, 845, 405);
        reportsPanel.add(reportScroll);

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
        refreshCourses();
        refreshDepartments();
        refreshRegistrations();
        refreshStudentBox();
        refreshCourseBox();
        fillReportValues();
    }

    private void setStatus(String text) {
        statusLabel.setText(text);
    }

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
                new String(passwordField.getPassword()),
                (Integer) levelBox.getSelectedItem(),
                department,
                program);

        if (admin.addStudent(fm, student)) {
            setStatus("Added student " + student.getId() + ".");
            refreshAll();
        } else {
            setStatus("Nothing added: the ID is already used, or a field is empty.");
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
        JPanel content = new JPanel(new java.awt.BorderLayout(0, 8));
        content.add(new JLabel("updateStudent() changes the name and the level only."), java.awt.BorderLayout.NORTH);
        content.add(form, java.awt.BorderLayout.CENTER);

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
        String keyword = studentSearchField.getText();
        Student student = admin.searchStudent(fm, keyword);
        if (student == null) {
            student = findStudent(keyword);
        }
        if (student == null) {
            setStatus("No student matches that ID, name or email.");
            return;
        }
        selectStudentRow(student.getId());
        setStatus("Found " + student.getId() + " - " + student.getName() + ".");
    }

    // searchStudent() takes an exact ID or a first-name match, so a partial word is looked for here.
    private Student findStudent(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return null;
        }
        String text = keyword.trim().toLowerCase();
        for (Student student : admin.listStudents(fm)) {
            if (containsText(student.getId(), text)
                    || containsText(student.getName(), text)
                    || containsText(student.getEmail(), text)) {
                return student;
            }
        }
        return null;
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

    private void refreshDepartments() {
        Department selected = (Department) deptBox.getSelectedItem();

        departmentsModel.setRowCount(0);
        shownDepartments.clear();
        for (Department department : fm.departments) {
            shownDepartments.add(department);
            departmentsModel.addRow(new Object[]{
                department.getDeptId(),
                department.getDeptName(),
                programText(department)
            });
        }

        deptBox.removeAllItems();
        for (Department department : fm.departments) {
            deptBox.addItem(department);
        }
        if (selected != null) {
            deptBox.setSelectedItem(selected);
        }
        fillDeptPrograms();
    }

    private Department selectedDepartment() {
        int row = departmentsTable.getSelectedRow();
        if (row < 0 || row >= shownDepartments.size()) {
            return null;
        }
        return shownDepartments.get(row);
    }

    private String programText(Department department) {
        if (department.getPrograms().isEmpty()) {
            return "-";
        }
        StringBuilder text = new StringBuilder();
        for (Program program : department.getPrograms()) {
            if (text.length() > 0) {
                text.append(", ");
            }
            text.append(program.getProgramName());
        }
        return text.toString();
    }

    private void fillDeptPrograms() {
        Program selected = (Program) deptProgramBox.getSelectedItem();
        deptProgramBox.removeAllItems();

        Department department = (Department) deptBox.getSelectedItem();
        if (department == null) {
            return;
        }
        for (Program program : department.getPrograms()) {
            deptProgramBox.addItem(program);
        }
        if (selected != null) {
            deptProgramBox.setSelectedItem(selected);
        }
    }

    private Program findProgram(Department department, String programId) {
        for (Program program : department.getPrograms()) {
            if (program.getProgramId() != null && program.getProgramId().equalsIgnoreCase(programId)) {
                return program;
            }
        }
        return null;
    }

    private void addDepartment() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();

        JPanel form = form(new String[]{"Department ID:", "Name:"},
                new Component[]{idField, nameField});

        if (JOptionPane.showConfirmDialog(this, form, "Add Department",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        Department department = new Department(idField.getText().trim(), nameField.getText().trim());
        if (admin.manageDepartment(fm, department)) {
            setStatus("Added department " + department.getDeptId() + ".");
            refreshAll();
        } else {
            setStatus("Nothing added: the department ID is empty or already used.");
        }
    }

    private void addProgram() {
        Department department = (Department) deptBox.getSelectedItem();
        if (department == null) {
            setStatus("Add a department first, then pick it in the list.");
            return;
        }

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();

        JPanel form = form(new String[]{"Department:", "Program ID:", "Program Name:"},
                new Component[]{new JLabel(department.getDeptName()), idField, nameField});

        if (JOptionPane.showConfirmDialog(this, form, "Add Program",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        String programId = idField.getText().trim();
        String programName = nameField.getText().trim();
        if (programId.isEmpty() || programName.isEmpty()) {
            setStatus("Nothing added: the program ID and the program name cannot be empty.");
            return;
        }
        if (findProgram(department, programId) != null) {
            setStatus("Nothing added: " + department.getDeptName() + " already has a program with the ID " + programId + ".");
            return;
        }

        department.addProgram(new Program(programId, programName));
        FileManager.saveData(fm);
        setStatus("Added program " + programId + " to " + department.getDeptName() + ".");
        refreshAll();
    }

    private void removeProgram() {
        Department department = (Department) deptBox.getSelectedItem();
        Program program = (Program) deptProgramBox.getSelectedItem();
        if (department == null || program == null) {
            setStatus("Pick a department and a program first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Remove program " + program.getProgramId() + " - " + program.getProgramName()
                + " from " + department.getDeptName() + "?\n"
                + "A student who is still on this program keeps it.",
                "Remove Program", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        department.removeProgram(program.getProgramId());
        FileManager.saveData(fm);
        setStatus("Removed program " + program.getProgramId() + " from " + department.getDeptName() + ".");
        refreshAll();
    }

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
                prerequisiteText(course)
            });
        }
    }

    private String prerequisiteText(Course course) {
        if (course.getPrerequisites().isEmpty()) {
            return "-";
        }
        StringBuilder text = new StringBuilder();
        for (Course prerequisite : course.getPrerequisites()) {
            if (text.length() > 0) {
                text.append(", ");
            }
            text.append(prerequisite.getCourseCode());
        }
        return text.toString();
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
            setStatus("Nothing added: the code is already used, or a field is empty, or the capacity is 0.");
        }
    }

    private void addPrerequisite() {
        if (fm.courses.size() < 2) {
            setStatus("Two courses are needed: one to take the prerequisite and one to be the prerequisite.");
            return;
        }

        Course selected = selectedCourse();
        JComboBox<Course> courseChoice = new JComboBox<>();
        JComboBox<Course> prerequisiteChoice = new JComboBox<>();
        for (Course course : fm.courses) {
            courseChoice.addItem(course);
            prerequisiteChoice.addItem(course);
        }
        if (selected != null) {
            courseChoice.setSelectedItem(selected);
        }

        JPanel form = form(new String[]{"Course:", "Prerequisite:"},
                new Component[]{courseChoice, prerequisiteChoice});
        JPanel content = new JPanel(new java.awt.BorderLayout(0, 8));
        content.add(new JLabel("The student must pass the prerequisite (grade 50 or more) before registering in the course."),
                java.awt.BorderLayout.NORTH);
        content.add(form, java.awt.BorderLayout.CENTER);

        if (JOptionPane.showConfirmDialog(this, content, "Add Prerequisite",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        Course course = (Course) courseChoice.getSelectedItem();
        Course prerequisite = (Course) prerequisiteChoice.getSelectedItem();
        if (course == null || prerequisite == null) {
            setStatus("Nothing added: pick a course and a prerequisite.");
            return;
        }
        if (course.getCourseCode().equalsIgnoreCase(prerequisite.getCourseCode())) {
            setStatus("Nothing added: a course cannot be its own prerequisite.");
            return;
        }
        for (Course existing : course.getPrerequisites()) {
            if (existing.getCourseCode().equalsIgnoreCase(prerequisite.getCourseCode())) {
                setStatus("Nothing added: " + prerequisite.getCourseCode()
                        + " is already a prerequisite of " + course.getCourseCode() + ".");
                return;
            }
        }

        course.addPrerequisite(prerequisite);
        FileManager.saveData(fm);
        setStatus("Added " + prerequisite.getCourseCode()
                + " as a prerequisite of " + course.getCourseCode() + ".");
        refreshCourses();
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
        JPanel content = new JPanel(new java.awt.BorderLayout(0, 8));
        content.add(new JLabel("updateCourse() changes the title and the capacity only."), java.awt.BorderLayout.NORTH);
        content.add(form, java.awt.BorderLayout.CENTER);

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
            refreshCourses();
        } else {
            setStatus("Nothing updated: the title is empty or the capacity is 0.");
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

    private void searchCourse() {
        String keyword = courseSearchField.getText();
        Course course = admin.searchCourse(fm, keyword);
        if (course == null) {
            course = findCourse(keyword);
        }
        if (course == null) {
            setStatus("No course matches that code or title.");
            return;
        }
        selectCourseRow(course.getCourseCode());
        setStatus("Found " + course.getCourseCode() + " - " + course.getCourseTitle() + ".");
    }

    // searchCourse() takes an exact code, so a partial word is looked for here.
    private Course findCourse(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return null;
        }
        String text = keyword.trim().toLowerCase();
        for (Course course : admin.listCourses(fm)) {
            if (containsText(course.getCourseCode(), text) || containsText(course.getCourseTitle(), text)) {
                return course;
            }
        }
        return null;
    }

    private boolean containsText(String value, String text) {
        return value != null && value.toLowerCase().contains(text);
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

    private void fillReportValues() {
        String type = (String) reportTypeBox.getSelectedItem();
        reportValueBox.removeAllItems();
        if (type == null) {
            return;
        }

        if (type.equals("LEVEL")) {
            for (int level = 1; level <= 6; level++) {
                reportValueBox.addItem(String.valueOf(level));
            }
        } else if (type.equals("DEPT")) {
            for (Department department : fm.departments) {
                reportValueBox.addItem(department.getDeptName());
            }
        } else if (type.equals("PROGRAM")) {
            for (Department department : fm.departments) {
                for (Program program : department.getPrograms()) {
                    if (!reportValueListed(program.getProgramName())) {
                        reportValueBox.addItem(program.getProgramName());
                    }
                }
            }
        } else {
            reportValueBox.addItem("All");
        }
    }

    private boolean reportValueListed(String value) {
        for (int i = 0; i < reportValueBox.getItemCount(); i++) {
            if (reportValueBox.getItemAt(i).equalsIgnoreCase(value)) {
                return true;
            }
        }
        return false;
    }

    private void generateReport() {
        String type = (String) reportTypeBox.getSelectedItem();
        if (type == null) {
            setStatus("Pick a filter type first.");
            return;
        }

        String value = (String) reportValueBox.getSelectedItem();
        if (!type.equals("ALL") && value == null) {
            setStatus("Pick a value for the " + type + " filter first.");
            return;
        }

        String report = admin.generateStudentReport(fm, type, value);
        if (report == null || report.trim().isEmpty()) {
            reportArea.setText("No report to show: generateStudentReport() returned null."
                    + "\n\nThe method in Admin.java is still a TODO, so there is nothing to print yet."
                    + "\nFilter: " + type + (value == null ? "" : " = " + value));
            setStatus("generateStudentReport() returned null.");
            return;
        }

        reportArea.setText(report);
        reportArea.setCaretPosition(0);
        setStatus("Report generated for " + type + (value == null ? "" : " = " + value) + ".");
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

    // registerStudent only returns false, so the same two checks are used to name the reason.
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
