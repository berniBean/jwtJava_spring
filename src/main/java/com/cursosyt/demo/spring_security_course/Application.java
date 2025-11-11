package com.cursosyt.demo.spring_security_course;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	// @Bean
	// public CommandLineRunner createPasswordsCommand(PasswordEncoder passwordEncoder) {
	// 	return args -> {
	// 		System.out.println(passwordEncoder.encode("clave123"));
	// 		System.out.println(passwordEncoder.encode("clave456"));
	// 		System.out.println(passwordEncoder.encode("clave789"));
	// 	};
	// }

}
