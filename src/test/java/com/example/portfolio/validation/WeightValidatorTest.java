package com.example.portfolio.validation;

import com.example.portfolio.dto.GroupRequest;
import com.example.portfolio.exception.InvalidInputException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WeightValidatorTest {

    private WeightValidator weightValidator;

    @BeforeEach
    void setUp() {
        weightValidator = new WeightValidator();
    }

    @Test
    void testValidateWithExactly100Percent() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 30.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 40.0, 8.5, null));
        groups.add(new GroupRequest("Energy", 30.0, 10.0, null));

        assertDoesNotThrow(() -> weightValidator.validate(groups));
    }

    @Test
    void testValidateWith99Percent() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 30.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 40.0, 8.5, null));
        groups.add(new GroupRequest("Energy", 29.0, 10.0, null));

        assertDoesNotThrow(() -> weightValidator.validate(groups));
    }

    @Test
    void testValidateWith101Percent() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 30.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 40.0, 8.5, null));
        groups.add(new GroupRequest("Energy", 31.0, 10.0, null));

        assertDoesNotThrow(() -> weightValidator.validate(groups));
    }

    @Test
    void testValidateWithBelowMinimum() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 30.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 40.0, 8.5, null));
        groups.add(new GroupRequest("Energy", 28.0, 10.0, null));

        InvalidInputException exception = assertThrows(InvalidInputException.class, () -> weightValidator.validate(groups));
        assertTrue(exception.getMessage().contains("must be between 99%"));
        assertTrue(exception.getMessage().contains("98.0"));
    }

    @Test
    void testValidateWithAboveMaximum() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 30.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 40.0, 8.5, null));
        groups.add(new GroupRequest("Energy", 32.0, 10.0, null));

        InvalidInputException exception = assertThrows(InvalidInputException.class, () -> weightValidator.validate(groups));
        assertTrue(exception.getMessage().contains("must be between 99%"));
        assertTrue(exception.getMessage().contains("102.0"));
    }

    @Test
    void testValidateWithZeroWeights() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 0.0, 12.5, null));

        InvalidInputException exception = assertThrows(InvalidInputException.class, () -> weightValidator.validate(groups));
        assertTrue(exception.getMessage().contains("must be between 99%"));
    }

    @Test
    void testValidateWithHighWeights() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 50.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 60.0, 8.5, null));

        InvalidInputException exception = assertThrows(InvalidInputException.class, () -> weightValidator.validate(groups));
        assertTrue(exception.getMessage().contains("must be between 99%"));
        assertTrue(exception.getMessage().contains("110.0"));
    }

    @Test
    void testValidateWithSingleGroup() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 100.0, 12.5, null));

        assertDoesNotThrow(() -> weightValidator.validate(groups));
    }

    @Test
    void testValidateWithMultipleGroups() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 25.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 25.0, 8.5, null));
        groups.add(new GroupRequest("Energy", 25.0, 10.0, null));
        groups.add(new GroupRequest("Healthcare", 25.0, 9.0, null));

        assertDoesNotThrow(() -> weightValidator.validate(groups));
    }

    @Test
    void testValidateErrorMessageFormat() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 50.0, 12.5, null));

        InvalidInputException exception = assertThrows(InvalidInputException.class, () -> weightValidator.validate(groups));
        assertTrue(exception.getMessage().contains("Total portfolio weight must be between 99% and 101%"));
        assertTrue(exception.getMessage().contains("Current total:"));
    }

    @Test
    void testValidateWithDecimalWeights() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 33.33, 12.5, null));
        groups.add(new GroupRequest("Finance", 33.33, 8.5, null));
        groups.add(new GroupRequest("Energy", 33.34, 10.0, null));

        assertDoesNotThrow(() -> weightValidator.validate(groups));
    }
}

