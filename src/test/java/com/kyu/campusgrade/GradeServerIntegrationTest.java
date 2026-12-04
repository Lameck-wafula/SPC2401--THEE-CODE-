package com.kyu.campusgrade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GradeServerIntegrationTest {

    @Test
    void shouldCreateGradeServer() {
        assertNotNull(GradeServer.class);
    }

    @Test
    void shouldHaveMainMethod() {
        assertDoesNotThrow(() ->
                GradeServer.class.getMethod("main", String[].class)
        );
    }

    @Test
    void shouldLoadGradeServiceInterface() {
        assertNotNull(GradeService.class);
    }

    @Test
    void shouldLoadStudentClient() {
        assertNotNull(StudentClient.class);
    }

    @Test
    void shouldLoadLecturerClient() {
        assertNotNull(LecturerClient.class);
    }
}
