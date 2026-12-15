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
    public boolean addProgram(Program p) {
        if (p == null || p.getProgramId() == null || p.getProgramId().trim().isEmpty()
                || p.getProgramName() == null || p.getProgramName().trim().isEmpty()) {
            return false;
        }
        for (Program program : programs) {
            if (program.getProgramId().trim().equalsIgnoreCase(p.getProgramId().trim())
                    || program.getProgramName().trim().equalsIgnoreCase(p.getProgramName().trim())) {
                return false;
            }
        }
        this.programs.add(p);
        return true;
    }

    public boolean removeProgram(String programID) {
        if (programID == null || programID.trim().isEmpty()) {
            return false;
        }
        String targetId = programID.trim();
        for (int i = 0; i < programs.size(); i++) {
            Program program = programs.get(i);
            if (program.getProgramId() != null && program.getProgramId().trim().equalsIgnoreCase(targetId)) {
                this.programs.remove(i);
                return true;
            }
        }
        return false;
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
