package org.maslov.trobot;

import org.springframework.boot.SpringApplication;

public class TestTrobotApplication {

	public static void main(String[] args) {
		SpringApplication.from(TrobotApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
