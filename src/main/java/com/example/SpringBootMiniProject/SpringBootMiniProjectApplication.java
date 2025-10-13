package com.example.SpringBootMiniProject;

import com.example.SpringBootMiniProject.Student.student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@RestController
public class SpringBootMiniProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootMiniProjectApplication.class, args);
	}
	@GetMapping
	public List<student> hello() {
	return List.of(
		new student(1L, LocalDate.of(2000, 1, 1), "John Doe", 23)
	);

	}}



