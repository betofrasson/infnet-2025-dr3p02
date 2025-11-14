package com.infnet.dr3tp02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication
@EnableWebMvc
@RestController
public class Dr3tp02Application {

	@RequestMapping("/")
	String home(){
		return "Projeto Spring Boot - TP02";
	}

	public static void main(String[] args) {
		SpringApplication.run(Dr3tp02Application.class, args);
	}

}
