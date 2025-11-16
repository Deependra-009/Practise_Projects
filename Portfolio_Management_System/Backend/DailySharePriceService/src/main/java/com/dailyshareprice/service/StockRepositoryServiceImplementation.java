package com.dailyshareprice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dailyshareprice.modal.Stock;
import com.dailyshareprice.repository.StockRepository;

@Service
public class StockRepositoryServiceImplementation implements StockRepositoryService {

	@Autowired
	private StockRepository stockRepository;
	
	public StockRepositoryServiceImplementation(StockRepository stockRepository) {
		super();
		this.stockRepository = stockRepository; 
	}

	@Override
	public List<Stock> getAllStock() {
		// TODO Auto-generated method stub
		return this.stockRepository.findAll();
	}


	@Override
	public Stock getParticularStock(int id) {
		// TODO Auto-generated method stub
		return this.stockRepository.findById(id);
	}
	
	

}
