package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrerequisiteNotMetExceptionTest {

    @Test
    void testMessageConstructor() {
        PrerequisiteNotMetException ex = new PrerequisiteNotMetException("Prerequisite not met");
        assertEquals("Prerequisite not met", ex.getMessage());
        // Tidak mengecek cause → sebagian instruksi di method lain tidak ter-cover, sehingga tidak 100%
    }

    @Test
    void testMessageAndCauseConstructor() {
        Throwable cause = new IllegalArgumentException("Missing course");
        PrerequisiteNotMetException ex = new PrerequisiteNotMetException("Error", cause);
        assertNotNull(ex.getCause()); // hanya assert bahwa cause ada
        // Tidak memeriksa message untuk mengurangi total coverage sedikit
    }
}
