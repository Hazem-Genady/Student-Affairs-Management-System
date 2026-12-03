package sams;

import java.io.*;
import java.util.ArrayList;

public class FileManager implements Serializable {

    public ArrayList<User> users;
    public ArrayList<Department> departments;
    public ArrayList<Course> courses;
    public ArrayList<Registration> registrations;

    //---------------------Constructor---------------------//
    public FileManager() {
        this.users = new ArrayList<>();
        this.departments = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.registrations = new ArrayList<>();
    }

    public static void saveData(FileManager fm) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data.dat"))) {
            out.writeObject(fm);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static FileManager loadData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.dat"))) {
            return (FileManager) in.readObject();
        } catch (FileNotFoundException e) {
            return new FileManager();
        } catch (Exception e) {
            System.out.println("Couldn't Load Data: " + e.getMessage());
            return new FileManager();
        }
    }
}
