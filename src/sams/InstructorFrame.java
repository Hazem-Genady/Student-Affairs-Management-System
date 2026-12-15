package sams;

import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class InstructorFrame extends JFrame {

    private final FileManager fm;
    private final Instructor instructor;

    private JComboBox<Course> courseBox;
    private DefaultTableModel studentsModel;
    private JTable studentsTable;
    private JTextField gradeField;
    private JTextField attendanceField;
    private JLabel statusLabel;

    private final ArrayList<Student> shownStudents = new ArrayList<>();

    public InstructorFrame(FileManager fm, Instructor instructor) {
        this.fm = fm;
        this.instructor = instructor;

        initComponents();

        setTitle("SAMS - Instructor - " + instructor.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 560);
        setResizable(false);
        setLocationRelativeTo(null);
        refreshCourses();
        setVisible(true);
    }

    private void initComponents() {
        setLayout(null);

        courseBox = new JComboBox<>();
        courseBox.setBounds(70, 12, 240, 28);
        courseBox.addActionListener(e -> refreshStudents());
        add(courseBox);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(10, 15, 55, 25);
        add(courseLabel);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(320, 10, 97, 30);
        refreshButton.addActionListener(e -> {
            refreshCourses();
            refreshStudents();
        });
        add(refreshButton);

        JLabel gradeLabel = new JLabel("Grade (0 - 100):");
        gradeLabel.setBounds(10, 55, 107, 25);
        add(gradeLabel);

        gradeField = new JTextField();
        gradeField.setBounds(122, 52, 80, 28);
        add(gradeField);

        JButton gradeButton = new JButton("Record Grade");
        gradeButton.setBounds(210, 50, 138, 30);
        gradeButton.addActionListener(e -> recordGrade());
        add(gradeButton);

        JLabel attendanceLabel = new JLabel("Attendance entry:");
        attendanceLabel.setBounds(10, 95, 129, 25);
        add(attendanceLabel);

        attendanceField = new JTextField();
        attendanceField.setBounds(144, 92, 200, 28);
        add(attendanceField);

        JButton attendanceButton = new JButton("Record Attendance");
        attendanceButton.setBounds(352, 90, 177, 30);
        attendanceButton.addActionListener(e -> recordAttendance());
        add(attendanceButton);

        JButton reportButton = new JButton("Attendance Report");
        reportButton.setBounds(537, 90, 176, 30);
        reportButton.addActionListener(e -> showAttendanceReport());
        add(reportButton);

        studentsModel = readOnlyModel(new Object[]{"ID", "Name", "Grade", "Attendance entries"});
        studentsTable = new JTable(studentsModel);

        JScrollPane scroll = new JScrollPane(studentsTable);
        scroll.setBounds(10, 135, 790, 370);
        add(scroll);

        statusLabel = new JLabel(" ");
        statusLabel.setBounds(10, 515, 790, 25);
        add(statusLabel);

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

    private void refreshCourses() {
        Course selected = (Course) courseBox.getSelectedItem();
        courseBox.removeAllItems();
        for (Course course : fm.courses) {
            courseBox.addItem(course);
        }
        if (selected != null) {
            courseBox.setSelectedItem(selected);
        }
        refreshStudents();
    }

    private void refreshStudents() {
        Student selected = selectedStudent();

        studentsModel.setRowCount(0);
        shownStudents.clear();

        Course course = (Course) courseBox.getSelectedItem();
        if (course == null) {
            return;
        }
        for (Registration registration : course.getRegistrations()) {
            if (registration == null || registration.getStudent() == null) {
                continue;
            }
            Student student = registration.getStudent();
            shownStudents.add(student);
            studentsModel.addRow(new Object[]{
                student.getId(),
                student.getName(),
                gradeText(registration.getGrade()),
                attendanceText(registration)
            });
        }

        if (selected != null) {
            selectStudentRow(selected.getId());
        }
    }

    private void selectStudentRow(String id) {
        for (int i = 0; i < shownStudents.size(); i++) {
            if (shownStudents.get(i).getId().equalsIgnoreCase(id)) {
                studentsTable.setRowSelectionInterval(i, i);
                return;
            }
        }
    }

    private Student selectedStudent() {
        int row = studentsTable.getSelectedRow();
        if (row < 0 || row >= shownStudents.size()) {
            return null;
        }
        return shownStudents.get(row);
    }

    private void recordGrade() {
        Course course = (Course) courseBox.getSelectedItem();
        Student student = selectedStudent();
        if (course == null || student == null) {
            setStatus("Pick a course and select a student in the table first.");
            return;
        }

        double grade;
        try {
            grade = Double.parseDouble(gradeField.getText().trim());
        } catch (NumberFormatException ex) {
            setStatus("The grade must be a number, for example 85 or 72.5.");
            return;
        }

        if (instructor.recordGrade(fm, student, course, grade)) {
            setStatus("Recorded " + grade + " for " + student.getName() + " in " + course.getCourseCode() + ".");
            gradeField.setText("");
            refreshStudents();
        } else {
            setStatus("Not recorded: the grade must be between 0 and 100, and the student must be registered in this course.");
        }
    }

    private void recordAttendance() {
        Course course = (Course) courseBox.getSelectedItem();
        Student student = selectedStudent();
        if (course == null || student == null) {
            setStatus("Pick a course and select a student in the table first.");
            return;
        }

        String entry = attendanceField.getText().trim();
        if (entry.isEmpty()) {
            setStatus("Type the attendance entry first, for example: Week 3 - present.");
            return;
        }

        if (instructor.recordAttendance(fm, student, course, entry)) {
            setStatus("Added attendance for " + student.getName() + ": " + entry);
            attendanceField.setText("");
            refreshStudents();
        } else {
            setStatus("Not added: the student is not registered in this course.");
        }
    }

    private void showAttendanceReport() {
        Course course = (Course) courseBox.getSelectedItem();
        if (course == null) {
            setStatus("Pick a course first.");
            return;
        }

        String report = instructor.generateAttendanceReport(fm, course);
        JTextArea area = new JTextArea(report, 22, 60);
        area.setEditable(false);
        area.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                "Attendance Report - " + course.getCourseCode(), JOptionPane.INFORMATION_MESSAGE);
    }

    private String attendanceText(Registration registration) {
        if (registration.getAttendanceRecord().isEmpty()) {
            return "None";
        }
        StringBuilder text = new StringBuilder();
        for (String record : registration.getAttendanceRecord()) {
            if (text.length() > 0) {
                text.append(" | ");
            }
            text.append(record);
        }
        return text.toString();
    }

    private String gradeText(double grade) {
        if (grade < 0) {
            return "Not graded";
        }
        return String.valueOf(grade);
    }

    private void setStatus(String text) {
        statusLabel.setText(text);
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
