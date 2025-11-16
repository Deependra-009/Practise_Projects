package com.dailyshareprice.modal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
public class PortfolioMutualFund {
	

	private int id;
	
	private int portfolioId;
	
	private int mutualId;

}

