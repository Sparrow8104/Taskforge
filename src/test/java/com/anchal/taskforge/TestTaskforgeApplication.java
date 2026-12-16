package com.anchal.taskforge;

import org.springframework.boot.SpringApplication;

public class TestTaskforgeApplication {

	public static void main(String[] args) {
		SpringApplication.from(TaskforgeApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
