package com.dailymutualfund.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import com.dailymutualfund.DTO.ValidatingDTO;

@FeignClient(url = "http://localhost:8085/authorization", name = "authorization-service")
public interface AuthFeignClient {
	
	@GetMapping("/validate")
	public ValidatingDTO checkToken(@RequestHeader("Authorization") String token);
	
	

}
