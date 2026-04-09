package com.ugines.therapyflow;

import org.springframework.boot.SpringApplication;

public class TestTherapyflowApplication {

	public static void main(String[] args) {
		SpringApplication.from(TherapyflowApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
