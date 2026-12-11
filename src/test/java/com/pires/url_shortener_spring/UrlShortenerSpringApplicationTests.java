package com.pires.url_shortener_spring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;


@Testcontainers
@Import(TestcontainersConfiguration.class)
@ActiveProfiles("dev")
@SpringBootTest
class UrlShortenerSpringApplicationTests {

	@Test
	void contextLoads() {
	}

}
