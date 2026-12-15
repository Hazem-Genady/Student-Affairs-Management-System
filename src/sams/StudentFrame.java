package sams;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class StudentFrame extends JFrame {

    private final FileManager fm;
    private final Student student;

    private DefaultTableModel historyModel;
    private JTable historyTable;
    private JTextArea historyArea;
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JTextArea detailsArea;
    private JLabel statusLabel;

    public StudentFrame(FileManager fm, Student student) {
        this.fm = fm;
        this.student = student;

        initComponents();

        setTitle("SAMS - Student - " + student.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 580);
        setResizable(false);
        setLocationRelativeTo(null);
        nameField.setText(student.getName());
        emailField.setText(student.getEmail());
        refreshHistory();
        refreshDetails();
        setVisible(true);
    }

    private void initComponents() {
        setLayout(null);

        historyModel = readOnlyModel(new Object[]{"Course", "Title", "Grade", "Attendance entries"});
        historyTable = new JTable(historyModel);
        historyArea = new JTextArea();

        nameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        detailsArea = new JTextArea();

        JPanel historyPanel = new JPanel();
        historyPanel.setLayout(null);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(10, 10, 90, 30);
        refreshButton.addActionListener(e -> refreshHistory());
        historyPanel.add(refreshButton);

        JScrollPane tableScroll = new JScrollPane(historyTable);
        tableScroll.setBounds(10, 50, 760, 240);
        historyPanel.add(tableScroll);

        historyArea.setEditable(false);
        JScrollPane textScroll = new JScrollPane(historyArea);
        textScroll.setBounds(10, 300, 760, 160);
        textScroll.setBorder(BorderFactory.createTitledBorder("viewAcademicHistory()"));
        historyPanel.add(textScroll);

        JPanel profilePanel = new JPanel();
        profilePanel.setLayout(null);

        JLabel noteLabel = new JLabel(
                "updateStudentProfile() saves name, email and password together, so type the password too.");
        noteLabel.setBounds(10, 10, 750, 25);
        profilePanel.add(noteLabel);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(10, 50, 80, 25);
        profilePanel.add(nameLabel);

        nameField.setBounds(100, 47, 240, 28);
        profilePanel.add(nameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(10, 90, 80, 25);
        profilePanel.add(emailLabel);

        emailField.setBounds(100, 87, 240, 28);
        profilePanel.add(emailField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(10, 130, 80, 25);
        profilePanel.add(passwordLabel);

        passwordField.setBounds(100, 127, 240, 28);
        profilePanel.add(passwordField);

        JButton saveButton = new JButton("Save Profile");
        saveButton.setBounds(100, 170, 130, 30);
        saveButton.addActionListener(e -> saveProfile());
        profilePanel.add(saveButton);

        detailsArea.setEditable(false);
        JScrollPane detailsScroll = new JScrollPane(detailsArea);
        detailsScroll.setBounds(10, 215, 750, 240);
        detailsScroll.setBorder(BorderFactory.createTitledBorder("getFullDetails()"));
        profilePanel.add(detailsScroll);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBounds(10, 10, 790, 500);
        tabs.addTab("Academic History", historyPanel);
        tabs.addTab("My Profile", profilePanel);
        add(tabs);

        statusLabel = new JLabel(" ");
        statusLabel.setBounds(10, 520, 790, 25);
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

    private void refreshHistory() {
        historyModel.setRowCount(0);
        for (Registration registration : student.getRegistrations()) {
            if (registration == null || registration.getCourse() == null) {
                continue;
            }
            historyModel.addRow(new Object[]{
                registration.getCourse().getCourseCode(),
                registration.getCourse().getCourseTitle(),
                gradeText(registration.getGrade()),
                registration.getAttendanceRecord().size()
            });
        }
        historyArea.setText(student.viewAcademicHistory());
    }

    private String gradeText(double grade) {
        if (grade < 0) {
            return "Not graded";
        }
        return String.valueOf(grade);
    }

    private void saveProfile() {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        if (student.updateStudentProfile(fm, name, email, password)) {
            setStatus("Profile saved.");
            setTitle("SAMS - Student - " + student.getName());
            passwordField.setText("");
            nameField.setText(student.getName());
            emailField.setText(student.getEmail());
            refreshDetails();
        } else {
            setStatus("Not saved: the name and the password cannot be empty, and the email needs an @.");
        }
    }

    private void refreshDetails() {
        detailsArea.setText(student.getFullDetails());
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
