package com.github.david0.dynamic_config_test;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties("my-properties")
@Component
public class MyProperties {
	private String name = "initial";


	public void setName(String name) {
		this.name = name;
	}


	public String getName() {
		return name;
	}
}
