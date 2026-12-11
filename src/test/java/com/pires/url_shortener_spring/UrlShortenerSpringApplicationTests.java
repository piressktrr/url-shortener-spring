package com.pires.url_shortener_spring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class UrlShortenerSpringApplicationTests {

	@Test
	void contextLoads() {
	}

}
