package com.example.portfolio.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GroupRequestTest {

    @Test
    void testGroupRequestConstructorWithAllFields() {
        GroupRequest request = new GroupRequest("Tech", 30.0, 12.5, 10.0);
        assertEquals("Tech", request.getGroupName());
        assertEquals(30.0, request.getWeightPct());
        assertEquals(12.5, request.getReturnPct());
        assertEquals(10.0, request.getFallbackReturnPct());
    }

    @Test
    void testGroupRequestConstructorNoArgs() {
        GroupRequest request = new GroupRequest();
        assertNull(request.getGroupName());
        assertNull(request.getWeightPct());
        assertNull(request.getReturnPct());
        assertNull(request.getFallbackReturnPct());
    }

    @Test
    void testGroupRequestSettersAndGetters() {
        GroupRequest request = new GroupRequest();
        request.setGroupName("Finance");
        request.setWeightPct(40.0);
        request.setReturnPct(8.5);
        request.setFallbackReturnPct(7.0);

        assertEquals("Finance", request.getGroupName());
        assertEquals(40.0, request.getWeightPct());
        assertEquals(8.5, request.getReturnPct());
        assertEquals(7.0, request.getFallbackReturnPct());
    }

    @Test
    void testGroupRequestWithNullReturnPct() {
        GroupRequest request = new GroupRequest("Tech", 30.0, null, 10.0);
        assertNull(request.getReturnPct());
        assertEquals(10.0, request.getFallbackReturnPct());
    }

    @Test
    void testGroupRequestWithNullFallback() {
        GroupRequest request = new GroupRequest("Tech", 30.0, 12.5, null);
        assertEquals(12.5, request.getReturnPct());
        assertNull(request.getFallbackReturnPct());
    }

    @Test
    void testGroupRequestEquality() {
        GroupRequest request1 = new GroupRequest("Tech", 30.0, 12.5, 10.0);
        GroupRequest request2 = new GroupRequest("Tech", 30.0, 12.5, 10.0);
        assertEquals(request1, request2);
    }

    @Test
    void testGroupRequestInequality() {
        GroupRequest request1 = new GroupRequest("Tech", 30.0, 12.5, 10.0);
        GroupRequest request2 = new GroupRequest("Finance", 30.0, 12.5, 10.0);
        assertNotEquals(request1, request2);
    }

    @Test
    void testGroupRequestToString() {
        GroupRequest request = new GroupRequest("Tech", 30.0, 12.5, 10.0);
        String toString = request.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("Tech"));
        assertTrue(toString.contains("30.0"));
    }
}

