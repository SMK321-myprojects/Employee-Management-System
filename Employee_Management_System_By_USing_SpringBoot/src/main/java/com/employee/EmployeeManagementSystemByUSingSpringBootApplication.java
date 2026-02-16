package com.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

/*
 * @SpringBootApplication is the combination of @SpringBootConfiguration,@EnableAutoConfiguration,@ComponentScan.
 * It is used to run the spring boot project.
 * It is used to Enable Auto Configuration.
 * It is used to Enable Spring Boot Configuration.
 * It is used to show the path of Component Classes.
 * 
 * Note:-->If the SpringBootAppication is not used manually we need to use 
 * ---
 * @SpringBootConfiguration, @EnableAutoConfiguration, @ComponentScan
 * To run the spring boot project, to Enable Auto Configuration,
 * To Enable Spring Boot COnfiguration, to show the path of Component Classes
 * */



/*
 * @ComponentScan(basePackages="")
 * @EnableAutoConfiguration
 * @SpringBootConfiguration*/

@SpringBootApplication
public class EmployeeManagementSystemByUSingSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementSystemByUSingSpringBootApplication.class, args);
	}

}
