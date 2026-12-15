package sams;

import java.awt.EventQueue;

public class SamsApp {

    public static void main(String[] args) {
        FileManager fm = FileManager.loadData();

        if (fm.users.isEmpty()) {
            createSampleData(fm);
        }

        final FileManager data = fm;
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginFrame(data);
            }
        });
    }

    private static void createSampleData(FileManager fm) {
        Department cs = new Department("D01", "Computer Science");
        Program se = new Program("P01", "Software Engineering");
        cs.addProgram(se);
        fm.departments.add(cs);

        fm.users.add(new Admin("A01", "Ahmed", "admin@uni.edu", "1234"));
        fm.users.add(new Instructor("I01", "Dr. Omar", "doc@uni.edu", "1234", cs));
        fm.users.add(new Student("S01", "Beshair", "std@uni.edu", "1234", 2, cs, se));

        fm.courses.add(new Course("CS101", "Programming 1", 50));
z
        FileManager.saveData(fm);
    }
}
