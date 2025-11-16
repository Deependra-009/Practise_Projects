package com.dailyshareprice.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.dailyshareprice.modal.Stock;
import com.dailyshareprice.repository.StockRepository;


@SpringBootTest
public class TestStockRepositoryServiceImplementation {
	
	@Mock
	private StockRepository stockRepository;
	
	private StockRepositoryServiceImplementation stockService;
	
	
	@BeforeEach
	void setUp() {
		this.stockService=new StockRepositoryServiceImplementation(this.stockRepository);
	}

	
	@Test
	void getAllStock() {	
		stockService.getAllStock();
		verify(stockRepository).findAll();
	}
	
	@Test
	void getParticularStock() {

		stockService.getParticularStock(51);
		verify(stockRepository).findById(51);
		
	}
	
}
