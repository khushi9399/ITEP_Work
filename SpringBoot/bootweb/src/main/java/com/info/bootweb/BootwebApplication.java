package com.info.bootweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BootwebApplication {

	public static void main(String[] args) {
	 ApplicationContext context = SpringApplication.run(BootwebApplication.class, args);
	}

}
