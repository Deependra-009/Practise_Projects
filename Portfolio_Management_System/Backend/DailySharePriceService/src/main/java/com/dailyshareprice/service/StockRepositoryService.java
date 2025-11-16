package com.dailyshareprice.service;

import java.util.List;


import com.dailyshareprice.modal.Stock;


public interface StockRepositoryService {
	
	public List<Stock> getAllStock(); 
	public Stock getParticularStock(int id);

}
