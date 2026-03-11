package com.agusdev.springapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringappApplication {

	public static void main(String[] args)
	{
		SpringApplication.run(SpringappApplication.class, args);

		SpringappApplication app = new SpringappApplication();
		app.HolaMundo();

	}
	public void HolaMundo(){
		System.out.println("Hola Mundo");
	}

}
