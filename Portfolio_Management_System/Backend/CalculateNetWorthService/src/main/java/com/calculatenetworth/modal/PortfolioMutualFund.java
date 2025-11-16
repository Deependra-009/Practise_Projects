package com.calculatenetworth.modal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name="portfolio_mutual_table")
public class PortfolioMutualFund {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	@Column(name="portfolio_id") 
	private int portfolioId;
	
	@Column(name="mutual_id")
	private int mutualId;
	
	
	

}

