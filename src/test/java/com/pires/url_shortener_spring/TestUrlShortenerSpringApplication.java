package com.pires.url_shortener_spring;

import org.springframework.boot.SpringApplication;

public class TestUrlShortenerSpringApplication {

	public static void main(String[] args) {
		SpringApplication.from(UrlShortenerSpringApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
