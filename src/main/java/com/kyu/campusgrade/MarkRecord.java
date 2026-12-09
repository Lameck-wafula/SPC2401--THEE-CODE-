package com.kyu.campusgrade;

import java.io.Serializable;

public class MarkRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    private String studentId;
    private String unitCode;
    private int mark;
    private long submittedAt;

    public MarkRecord(String studentId, String unitCode, int mark) {
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException(
                    "Mark must be between 0 and 100."
            );
        }
        this.studentId = studentId;
        this.unitCode = unitCode;
        this.mark = mark;
        this.submittedAt = System.currentTimeMillis();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getUnitCode() {
        return unitCode;
    }

    public int getMark() {
        return mark;
    }

    public long getSubmittedAt() {
        return submittedAt;
    }
}