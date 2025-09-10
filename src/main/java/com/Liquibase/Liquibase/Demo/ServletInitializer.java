package com.Liquibase.Liquibase.Demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(LiquibaseDemoApplication.class);
	}
	public static void main(String[] args) {
		SpringApplication.run(LiquibaseDemoApplication.class, args);
	}

}
