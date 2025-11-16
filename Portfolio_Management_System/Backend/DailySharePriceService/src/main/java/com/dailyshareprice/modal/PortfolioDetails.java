package com.dailyshareprice.modal;

import java.util.ArrayList;
import java.util.List;



import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PortfolioDetails {
	
	private List<PortfolioStock> stock=new ArrayList<>();
	private List<PortfolioMutualFund> mutualFund=new ArrayList<>();
	private double networth;
	
	public PortfolioDetails(List<PortfolioStock> s,List<PortfolioMutualFund> mf){
		this.stock=s;
		this.mutualFund=mf;
	}

}
