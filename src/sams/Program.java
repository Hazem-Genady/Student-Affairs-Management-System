package sams;

import java.io.Serializable;

public class Program implements Serializable {

    private String programId;
    private String programName;

    public Program(String programId, String programName) {
        this.programId = programId;
        this.programName = programName;
    }

    public String getProgramId() {
        return programId;
    }

    public String getProgramName() {
        return programName;
    }

    @Override
    public String toString() {
        return this.programName;
    }
}
