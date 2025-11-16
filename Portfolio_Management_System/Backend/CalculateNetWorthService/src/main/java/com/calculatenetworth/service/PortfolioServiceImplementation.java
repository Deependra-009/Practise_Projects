package com.calculatenetworth.service;

import java.net.http.HttpResponse;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.calculatenetworth.modal.PortfolioDetails;
import com.calculatenetworth.modal.PortfolioMutualFund;
import com.calculatenetworth.modal.PortfolioStock;
import com.calculatenetworth.modal.Stock;
import com.calculatenetworth.repository.PortfolioMutualFundRepository;
import com.calculatenetworth.repository.PortfolioStockRepository;

@Service
public class PortfolioServiceImplementation {

	
	@Autowired
	private PortfolioStockRepository portfolioStockRepository;
	
	@Autowired
	private PortfolioMutualFundRepository portfolioMutualFundRepository;

	
	
	public PortfolioServiceImplementation(PortfolioStockRepository portfolioStockRepository,
			PortfolioMutualFundRepository portfolioMutualFundRepository) {
		super();
		this.portfolioStockRepository = portfolioStockRepository;
		this.portfolioMutualFundRepository = portfolioMutualFundRepository;
	}

	public List<PortfolioStock> getAllStock(int id) {
		List<PortfolioStock> stock_list=portfolioStockRepository.findByPortfolioId(id);
		return stock_list;
	}
	
	public List<PortfolioMutualFund> getAllMutualFund(int id){
		List<PortfolioMutualFund> mutual_fund_list=portfolioMutualFundRepository.findByPortfolioId(id);
		return mutual_fund_list;
	}
	
	public void deleteStock(int stockId,int stockCount){
		// TODO Auto-generated method stub
		System.out.println("id"+stockId);
		PortfolioStock stock=portfolioStockRepository.findById(stockId).get();
		if(stock.getStockCount()==stockCount) {
			this.portfolioStockRepository.delete(stock);
		}
		else {
			stock.setStockCount(stock.getStockCount()-stockCount);
			this.portfolioStockRepository.save(stock);
			System.out.println(stock.toString());
		}	
		
	}
	
	public void deleteMutualFund(int mutualFundId) {
		// TODO Auto-generated method stub
		PortfolioMutualFund mutualFund=portfolioMutualFundRepository.findByMutualId(mutualFundId);
		System.out.println("==>>"+mutualFund);
		this.portfolioMutualFundRepository.deleteById(mutualFund.getId());
		
	}
	

}
