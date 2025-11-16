package com.calculatenetworth.modal;

import javax.annotation.Generated;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Entity
@Table(name="portfolio_stock_table")
public class PortfolioStock {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	@Column(name="portfolio_id") 
	private int portfolioId;
	
	@Column(name="stock_id")
	private int stockId;
	
	@Column(name="stock_count")
	private int stockCount;

}
