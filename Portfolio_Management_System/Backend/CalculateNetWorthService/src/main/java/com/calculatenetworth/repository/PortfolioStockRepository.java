package com.calculatenetworth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.calculatenetworth.modal.PortfolioStock;

@Repository
public interface PortfolioStockRepository extends JpaRepository<PortfolioStock, Integer> {

	public List<PortfolioStock> findByPortfolioId(int id);
	public PortfolioStock findByStockId(int stockId);
	public void deleteById(int Id);
	
}
