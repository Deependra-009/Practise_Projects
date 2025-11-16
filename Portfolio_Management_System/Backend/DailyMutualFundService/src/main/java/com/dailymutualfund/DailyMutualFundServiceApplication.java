package com.dailymutualfund;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication
@EnableFeignClients
@EnableWebMvc
@Configuration
public class DailyMutualFundServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DailyMutualFundServiceApplication.class, args);
	}

}
