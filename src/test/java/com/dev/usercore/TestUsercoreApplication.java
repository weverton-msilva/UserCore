package com.dev.usercore;

import org.springframework.boot.SpringApplication;

public class TestUsercoreApplication {

	public static void main(String[] args) {
		SpringApplication.from(UsercoreApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
