package com.github.david0.dynamic_config_test;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.environment.EnvironmentChangeEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class PropertyLoggingService implements ApplicationListener<EnvironmentChangeEvent> {
	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	MyProperties myProperties;


	@Override
	public void onApplicationEvent(EnvironmentChangeEvent event) {
		log.info("from event: Current value is {}", myProperties.getName());
	}


	@Scheduled(fixedRate = 1000)
	public void scheduled() {
		log.info("from schedule: Current value is {}", myProperties.getName());
	}

}
