package com.kyu.campusgrade;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MarkStoreTest {

    private MarkStore markStore;

    @BeforeEach
    void setUp() {
        markStore = new MarkStore();
    }

    @Test
    void shouldStoreAndRetrieveMark() {
        MarkRecord record = new MarkRecord("ST001", "SPC2401", 85);

        markStore.save(record);

        assertEquals(85, markStore.findMark("ST001", "SPC2401").orElseThrow().getMark());
    }

    @Test
    void shouldRejectInvalidMarks() {
        assertThrows(IllegalArgumentException.class, () -> {
            new MarkRecord("ST001", "SPC2401", 150);
        });
    }

    @Test
    void shouldRejectNegativeMarks() {
        assertThrows(IllegalArgumentException.class, () -> {
            new MarkRecord("ST001", "SPC2401", -5);
        });
    }

    @Test
    void shouldAcceptZeroMarks() {
        assertDoesNotThrow(() -> {
            new MarkRecord("ST001", "SPC2401", 0);
        });
    }

    @Test
    void shouldAcceptMaximumMarks() {
        assertDoesNotThrow(() -> {
            new MarkRecord("ST001", "SPC2401", 100);
        });
    }
}
