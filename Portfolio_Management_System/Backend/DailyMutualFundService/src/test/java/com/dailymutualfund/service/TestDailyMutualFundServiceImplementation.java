package com.dailymutualfund.service;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.dailymutualfund.repository.MutualFundRepository;
import com.dailymutualfund.service.MutualFundRepositoryServiceImplementation;

@SpringBootTest
public class TestDailyMutualFundServiceImplementation {
	
	@Mock
	private MutualFundRepository mutualFundRepository;
	
	private MutualFundRepositoryServiceImplementation mfservice;
	
	@BeforeEach
	void setUp() {
		this.mfservice=new MutualFundRepositoryServiceImplementation(this.mutualFundRepository);
	}
	
	
	@Test
	void getAllMutualFunds() {
		
		mfservice.getAllMutualFunds();
		verify(mutualFundRepository).findAll();
	}
	
	@Test
	void getParticularMutualFundDetail() {
		mfservice.getParticularMutualFundDetail(11);
		verify(mutualFundRepository).findById(11);
	}
	
	

}
