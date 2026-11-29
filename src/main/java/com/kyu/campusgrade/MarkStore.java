package com.kyu.campusgrade;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class MarkStore {

    private final ConcurrentMap<String, MarkRecord> marks =
            new ConcurrentHashMap<>();

    private String createKey(String studentId, String unitCode) {
        return studentId + "|" + unitCode;
    }

    public void saveMark(String studentId, String unitCode, int mark) {

        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException(
                    "Mark must be between 0 and 100."
            );
        }

        MarkRecord record = new MarkRecord(studentId, unitCode, mark);

        marks.put(createKey(studentId, unitCode), record);
    }

    public void save(MarkRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("Mark record must not be null.");
        }
        marks.put(
                createKey(record.getStudentId(), record.getUnitCode()),
                record
        );
    }

    public Optional<MarkRecord> findMark(String studentId, String unitCode) {

        return Optional.ofNullable(
                marks.get(createKey(studentId, unitCode))
        );
    }

    public int getTotalMarks() {
        return marks.size();
    }
}
