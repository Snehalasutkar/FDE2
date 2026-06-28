package com.example.portfolio.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProcessingStatusTest {

    @Test
    void testProcessingStatusValues() {
        assertEquals(4, ProcessingStatus.values().length);
        assertArrayEquals(
                new ProcessingStatus[]{
                        ProcessingStatus.VALID,
                        ProcessingStatus.DEGRADED,
                        ProcessingStatus.REVIEW_REQUIRED,
                        ProcessingStatus.INVALID_INPUT
                },
                ProcessingStatus.values()
        );
    }

    @Test
    void testProcessingStatusValueOf() {
        assertEquals(ProcessingStatus.VALID, ProcessingStatus.valueOf("VALID"));
        assertEquals(ProcessingStatus.DEGRADED, ProcessingStatus.valueOf("DEGRADED"));
        assertEquals(ProcessingStatus.REVIEW_REQUIRED, ProcessingStatus.valueOf("REVIEW_REQUIRED"));
        assertEquals(ProcessingStatus.INVALID_INPUT, ProcessingStatus.valueOf("INVALID_INPUT"));
    }

    @Test
    void testProcessingStatusInvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> ProcessingStatus.valueOf("UNKNOWN"));
    }

    @Test
    void testProcessingStatusOrdinal() {
        assertEquals(0, ProcessingStatus.VALID.ordinal());
        assertEquals(1, ProcessingStatus.DEGRADED.ordinal());
        assertEquals(2, ProcessingStatus.REVIEW_REQUIRED.ordinal());
        assertEquals(3, ProcessingStatus.INVALID_INPUT.ordinal());
    }

    @Test
    void testProcessingStatusName() {
        assertEquals("VALID", ProcessingStatus.VALID.name());
        assertEquals("DEGRADED", ProcessingStatus.DEGRADED.name());
        assertEquals("REVIEW_REQUIRED", ProcessingStatus.REVIEW_REQUIRED.name());
        assertEquals("INVALID_INPUT", ProcessingStatus.INVALID_INPUT.name());
    }
}

