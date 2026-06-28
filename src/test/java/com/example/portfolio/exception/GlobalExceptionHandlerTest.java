package com.example.portfolio.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.Instant;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void testHandleInvalidInput() {
        InvalidInputException exception = new InvalidInputException("Total weight must equal 100%");
        ResponseEntity<Map<String, Object>> response = handler.handleInvalidInput(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().containsKey("timestamp"));
        assertTrue(response.getBody().containsKey("status"));
        assertTrue(response.getBody().containsKey("error"));
        assertTrue(response.getBody().containsKey("message"));
        assertEquals(400, response.getBody().get("status"));
        assertEquals("INVALID_INPUT", response.getBody().get("error"));
        assertEquals("Total weight must equal 100%", response.getBody().get("message"));
    }

    @Test
    void testHandleInvalidInputTimestamp() {
        InvalidInputException exception = new InvalidInputException("Invalid data");
        ResponseEntity<Map<String, Object>> response = handler.handleInvalidInput(exception);

        assertNotNull(response.getBody());
        assertTrue(response.getBody().get("timestamp") instanceof Instant);
    }

    @Test
    void testHandleValidationError() {
        BindingResult bindingResult = mock(BindingResult.class);
        FieldError fieldError = mock(FieldError.class);

        when(fieldError.getDefaultMessage()).thenReturn("Group name is required");
        when(bindingResult.getFieldError()).thenReturn(fieldError);

        MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
        when(exception.getBindingResult()).thenReturn(bindingResult);

        ResponseEntity<Map<String, Object>> response = handler.handleValidation(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().get("status"));
        assertEquals("VALIDATION_ERROR", response.getBody().get("error"));
        assertEquals("Group name is required", response.getBody().get("message"));
    }

    @Test
    void testHandleGeneral() {
        Exception exception = new RuntimeException("Unexpected error occurred");
        ResponseEntity<Map<String, Object>> response = handler.handleGeneral(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(500, response.getBody().get("status"));
        assertEquals("INTERNAL_SERVER_ERROR", response.getBody().get("error"));
        assertEquals("Unexpected error occurred", response.getBody().get("message"));
    }

    @Test
    void testHandleGeneralWithNullMessage() {
        Exception exception = new RuntimeException();
        ResponseEntity<Map<String, Object>> response = handler.handleGeneral(exception);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    void testInvalidInputExceptionErrorType() {
        InvalidInputException exception = new InvalidInputException("Test error");
        ResponseEntity<Map<String, Object>> response = handler.handleInvalidInput(exception);

        assertEquals("INVALID_INPUT", response.getBody().get("error"));
    }

    @Test
    void testValidationErrorErrorType() {
        BindingResult bindingResult = mock(BindingResult.class);
        FieldError fieldError = mock(FieldError.class);

        when(fieldError.getDefaultMessage()).thenReturn("Validation failed");
        when(bindingResult.getFieldError()).thenReturn(fieldError);

        MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
        when(exception.getBindingResult()).thenReturn(bindingResult);

        ResponseEntity<Map<String, Object>> response = handler.handleValidation(exception);

        assertEquals("VALIDATION_ERROR", response.getBody().get("error"));
    }

    @Test
    void testHandleInvalidInputResponseBodyKeys() {
        InvalidInputException exception = new InvalidInputException("Error message");
        ResponseEntity<Map<String, Object>> response = handler.handleInvalidInput(exception);

        Map<String, Object> body = response.getBody();
        assertTrue(body.keySet().containsAll(java.util.Arrays.asList("timestamp", "status", "error", "message")));
    }

    @Test
    void testHandleGeneralResponseBodyKeys() {
        Exception exception = new Exception("Test exception");
        ResponseEntity<Map<String, Object>> response = handler.handleGeneral(exception);

        Map<String, Object> body = response.getBody();
        assertTrue(body.keySet().containsAll(java.util.Arrays.asList("timestamp", "status", "error", "message")));
    }

    @Test
    void testMultipleInvalidInputExceptions() {
        InvalidInputException exception1 = new InvalidInputException("Error 1");
        InvalidInputException exception2 = new InvalidInputException("Error 2");

        ResponseEntity<Map<String, Object>> response1 = handler.handleInvalidInput(exception1);
        ResponseEntity<Map<String, Object>> response2 = handler.handleInvalidInput(exception2);

        assertEquals("Error 1", response1.getBody().get("message"));
        assertEquals("Error 2", response2.getBody().get("message"));
    }
}

