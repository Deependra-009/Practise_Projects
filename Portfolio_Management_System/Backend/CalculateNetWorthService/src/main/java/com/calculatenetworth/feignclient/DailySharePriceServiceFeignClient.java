package com.calculatenetworth.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.calculatenetworth.modal.PortfolioDetails;
import com.calculatenetworth.modal.Stock;



@FeignClient(url = "http://localhost:8086/dailyshareprice", name = "dailyshareprice-service")
public interface DailySharePriceServiceFeignClient {
	
	@PostMapping("/getAllBuyStock")
	public List<Stock> getAllBuyStock(@RequestHeader("Authorization") String token,@RequestBody PortfolioDetails portfolioDetails);

}
