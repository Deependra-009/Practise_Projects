package com.dailyshareprice.controller;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.dailyshareprice.modal.Stock;
import com.dailyshareprice.service.StockRepositoryServiceImplementation;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class HttpRequestTest {

	
	@LocalServerPort
	private int port;
	
	@Autowired
	private StockRepositoryServiceImplementation stoImplementation;


	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	public void getAllStock() throws Exception {
		assertThat(this.restTemplate.getForObject("http://localhost:" + port + "/dailyshareprice/hello1",
				String.class)).contains("hello daily share service ");
	}
	
}
