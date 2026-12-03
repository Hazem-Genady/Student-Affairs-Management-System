package sams;

import java.io.Serializable;
import java.util.ArrayList;

public class Department implements Serializable {

    private String deptId;
    private String deptName;
    private ArrayList<Program> programs;

    //---------------------Constructor---------------------//
    public Department(String deptId, String deptName) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.programs = new ArrayList<>();
    }

    //---------------------Methods---------------------//
    public void addProgram(Program p) {
        boolean isExist = false;
        for (Program program : programs) {
            if (program.getProgramId().equals(p.getProgramId())) {
                isExist = true;
            }
        }
        if (isExist) {
            System.out.println("Error, A Program with this ID is already exist...");
        } else {
            this.programs.add(p);
            System.out.println("The Program is added successfully!");
        }
    }

    public void removeProgram(String programID) {
        boolean isExist = false;
        for (Program program : programs) {
            if (program.getProgramId().equalsIgnoreCase(programID)) {
                isExist = true;
                this.programs.remove(program);
                break;
            }
        }
        if (isExist) {
            System.out.println("The Program is removed successfully!");
        } else {
            System.out.println("Error, There is no program has this ID...");
        }
    }

    //--------------------Getters--------------------//
    public String getDeptId() {
        return deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public ArrayList<Program> getPrograms() {
        return programs;
    }

    @Override
    public String toString() {
        return this.deptName;
    }
}
