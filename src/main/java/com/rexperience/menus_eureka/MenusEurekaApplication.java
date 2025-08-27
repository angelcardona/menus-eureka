package com.rexperience.menus_eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class MenusEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MenusEurekaApplication.class, args);
	}

}
