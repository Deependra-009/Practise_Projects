package com.calculatenetworth.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.calculatenetworth.modal.PortfolioMutualFund;
import com.calculatenetworth.modal.PortfolioStock;
import com.calculatenetworth.repository.PortfolioMutualFundRepository;
import com.calculatenetworth.repository.PortfolioStockRepository;

@SpringBootTest
public class TestService {
	
	@Autowired
	PortfolioStockRepository portfolioStockRepository;
	
	@Autowired
	PortfolioMutualFundRepository portfolioMutualFundRepository;
	
	@Autowired
	PortfolioServiceImplementation portfolioServiceImplementation;
	
	@Test
	void getAllStock() {
		List<PortfolioStock> list=portfolioStockRepository.findByPortfolioId(104);
		assertThat(list).size().isGreaterThan(0);
			
	}
	
	@Test
	void getAllMutualFund() {
		List<PortfolioMutualFund> list=portfolioMutualFundRepository.findByPortfolioId(104);
		assertThat(list).size().isGreaterThan(0);
	}

}

