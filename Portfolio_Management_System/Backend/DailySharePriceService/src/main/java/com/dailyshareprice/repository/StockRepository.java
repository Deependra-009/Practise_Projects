package com.dailyshareprice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dailyshareprice.modal.Stock;

@Repository
public interface StockRepository extends JpaRepository<Stock,Integer> {
	
	public Stock findById(int id);

}
