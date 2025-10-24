package com.github.david0.dynamic_config_test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@ComponentScan(basePackages = "com.github.david0.dynamic_config_test")
public class DynamicConfigTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(DynamicConfigTestApplication.class, args);
	}

}
