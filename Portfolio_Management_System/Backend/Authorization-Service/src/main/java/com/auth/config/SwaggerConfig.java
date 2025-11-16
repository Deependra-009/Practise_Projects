package com.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.*;
import io.jsonwebtoken.lang.Collections;
import springfox.documentation.RequestHandler;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@Configuration
public class SwaggerConfig {

	@Bean
	public Docket api() {
		
		return new Docket(DocumentationType.SWAGGER_2)
				.apiInfo(getInfo()) 
				.select()
				.paths(PathSelectors.any())
				.apis(RequestHandlerSelectors.any())
				.build()
				;
	}
	public ApiInfo getInfo() {
		return new ApiInfo(
				"Portfolio Management System : Authorization Microservice",
				"This project is developed by POD-3",
				"101",
				"Terms of service",
				new Contact("POD-3", "cognizant.com", "INTCDE22IJ029"),
				"License of APIS",
				"API License URL",
				new ArrayList<>()
				);
	}
	
}
