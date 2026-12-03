package sams;

public class SAMS {

    private static void initSeedData(FileManager fm) {
        Department cs = new Department("D01", "Computer Science");
        Program se = new Program("P01", "Software Engineering");
        cs.addProgram(se);
        fm.departments.add(cs);

        fm.users.add(new Admin("A01", "Ahmed", "admin@uni.edu", "1234"));
        fm.users.add(new Instructor("I01", "Dr. Omar", "doc@uni.edu", "1234", cs));
        fm.users.add(new Student("S01", "Beshair", "std@uni.edu", "1234", 2, cs, se));

        fm.courses.add(new Course("CS101", "Programming 1", 50));

        FileManager.saveData(fm);
    }

    public static void main(String[] args) {
        FileManager fm = FileManager.loadData();

        if (fm.users.isEmpty()) {
            initSeedData(fm);
        }
        System.out.println(fm.users);
    }
}
