package com.example.portfolio.dto;

import com.example.portfolio.enums.PricingMode;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class GroupContributionTest {

    @Test
    void testGroupContributionConstructorWithAllFields() {
        Instant now = Instant.now();
        GroupContribution contribution = new GroupContribution(
                "Tech",
                25.5,
                PricingMode.PRIMARY
        );
        assertEquals("Tech", contribution.getGroupName());
        assertEquals(25.5, contribution.getContributionPct());
        assertEquals(PricingMode.PRIMARY, contribution.getPricingMode());
    }

    @Test
    void testGroupContributionConstructorNoArgs() {
        GroupContribution contribution = new GroupContribution();
        assertNull(contribution.getGroupName());
        assertNull(contribution.getContributionPct());
        assertNull(contribution.getPricingMode());
    }

    @Test
    void testGroupContributionSettersAndGetters() {
        GroupContribution contribution = new GroupContribution();

        contribution.setGroupName("Finance");
        contribution.setContributionPct(15.0);
        contribution.setPricingMode(PricingMode.FALLBACK_USED);

        assertEquals("Finance", contribution.getGroupName());
        assertEquals(15.0, contribution.getContributionPct());
        assertEquals(PricingMode.FALLBACK_USED, contribution.getPricingMode());
    }

    @Test
    void testGroupContributionWithFallbackMode() {
        GroupContribution contribution = new GroupContribution(
                "Energy",
                10.2,
                PricingMode.FALLBACK_USED
        );
        assertEquals(PricingMode.FALLBACK_USED, contribution.getPricingMode());
    }

    @Test
    void testGroupContributionEquality() {
        GroupContribution contribution1 = new GroupContribution("Tech", 25.5, PricingMode.PRIMARY);
        GroupContribution contribution2 = new GroupContribution("Tech", 25.5, PricingMode.PRIMARY);
        assertEquals(contribution1, contribution2);
    }

    @Test
    void testGroupContributionInequality() {
        GroupContribution contribution1 = new GroupContribution("Tech", 25.5, PricingMode.PRIMARY);
        GroupContribution contribution2 = new GroupContribution("Finance", 25.5, PricingMode.PRIMARY);
        assertNotEquals(contribution1, contribution2);
    }

    @Test
    void testGroupContributionToString() {
        GroupContribution contribution = new GroupContribution("Tech", 25.5, PricingMode.PRIMARY);
        String toString = contribution.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("Tech"));
        assertTrue(toString.contains("25.5"));
    }
}

