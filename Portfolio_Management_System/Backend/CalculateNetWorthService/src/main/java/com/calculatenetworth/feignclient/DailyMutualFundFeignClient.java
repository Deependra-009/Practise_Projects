package com.calculatenetworth.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.calculatenetworth.modal.MutualFund;

@FeignClient(url = "http://localhost:8087/dailymutualfund", name = "dailymutualfund-service")
public interface DailyMutualFundFeignClient {
	
	@PostMapping("/getAllBuyMutualFund")
	public List<MutualFund> getAllBuyMutualFund(@RequestHeader("Authorization") String token,@RequestBody com.calculatenetworth.modal.PortfolioDetails portfolioDetails);

}
