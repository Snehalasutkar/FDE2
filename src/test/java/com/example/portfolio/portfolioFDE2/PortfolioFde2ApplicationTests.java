package com.example.portfolio.portfolioFDE2;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PortfolioFde2ApplicationTests {

	@Autowired(required = false)
	private ApplicationContext applicationContext;

	@Test
	void contextLoads() {
		assertNotNull(applicationContext, "Application context should be loaded");
	}

	@Test
	void applicationContextNotNull() {
		assertNotNull(applicationContext);
	}

	@Test
	void testSpringBootApplicationAnnotation() {
		assertNotNull(applicationContext);
		assertDoesNotThrow(() -> {
			// Verify that the application can be started
			assertTrue(applicationContext.containsBean("attributionService"));
			assertTrue(applicationContext.containsBean("pricingService"));
			assertTrue(applicationContext.containsBean("weightValidator"));
			assertTrue(applicationContext.containsBean("requestCache"));
		});
	}

}
