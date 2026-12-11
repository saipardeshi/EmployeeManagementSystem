package com.mainapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "app.jwt.secret=test-only-jwt-secret-not-used-in-production")
class Demo7ApplicationTests {

	@Test
	void contextLoads() {
	}

}
