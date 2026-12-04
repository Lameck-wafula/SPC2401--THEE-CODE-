package com.kyu.campusgrade;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeServiceTest {

    private MarkStore markStore;

    @BeforeEach
    void setUp() {
        markStore = new MarkStore();
    }

    @Test
    void shouldRejectMarksAbove100() {
        assertThrows(IllegalArgumentException.class, () -> {
            markStore.saveMark("ST001", "SPC2401", 150);
        });
    }

    @Test
    void shouldRejectNegativeMarks() {
        assertThrows(IllegalArgumentException.class, () -> {
            markStore.saveMark("ST001", "SPC2401", -10);
        });
    }

    @Test
    void shouldAcceptValidMarks() {
        assertDoesNotThrow(() -> {
            markStore.saveMark("ST001", "SPC2401", 75);
        });
    }

    @Test
    void shouldAcceptZeroMarks() {
        assertDoesNotThrow(() -> {
            markStore.saveMark("ST001", "SPC2401", 0);
        });
    }

    @Test
    void shouldAcceptMaximumMarks() {
        assertDoesNotThrow(() -> {
            markStore.saveMark("ST001", "SPC2401", 100);
        });
    }
}
