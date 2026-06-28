package com.example.portfolio.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidInputExceptionTest {

    @Test
    void testInvalidInputExceptionWithMessage() {
        String message = "Invalid input provided";
        InvalidInputException exception = new InvalidInputException(message);

        assertEquals(message, exception.getMessage());
    }

    @Test
    void testInvalidInputExceptionIsRuntimeException() {
        InvalidInputException exception = new InvalidInputException("Test");
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void testInvalidInputExceptionThrowable() {
        String message = "Test exception";
        InvalidInputException exception = new InvalidInputException(message);

        assertThrows(InvalidInputException.class, () -> {
            throw exception;
        });
    }

    @Test
    void testInvalidInputExceptionCause() {
        String message = "Error message";
        InvalidInputException exception = new InvalidInputException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testInvalidInputExceptionStackTrace() {
        String message = "Test message";
        InvalidInputException exception = new InvalidInputException(message);

        assertNotNull(exception.getStackTrace());
        assertTrue(exception.getStackTrace().length > 0);
    }
}

