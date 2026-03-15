package com.palmtree.booking;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PalmtreeBookingServiceApplication {

	private static final Logger LOGGER = LoggerFactory.getLogger(PalmtreeBookingServiceApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(PalmtreeBookingServiceApplication.class, args);
	}

}
