package com.calculatenetworth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.calculatenetworth.modal.PortfolioMutualFund;

@Repository
public interface PortfolioMutualFundRepository extends JpaRepository<PortfolioMutualFund, Integer> {

	public List<PortfolioMutualFund> findByPortfolioId(int id);
	public PortfolioMutualFund findByMutualId(int mutualId);
	public void deleteById(int id);
}
