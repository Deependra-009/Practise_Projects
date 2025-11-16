package com.dailymutualfund.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.dailymutualfund.feignclient.AuthFeignClient;
import com.dailymutualfund.modal.MutualFund;
import com.dailymutualfund.modal.PortfolioDetails;
import com.dailymutualfund.modal.PortfolioMutualFund;
import com.dailymutualfund.modal.PortfolioStock;
import com.dailymutualfund.service.MutualFundRepositoryService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@CrossOrigin
public class MutualFundController {

	@Autowired
	private AuthFeignClient authFeignClient;

	@Autowired
	private MutualFundRepositoryService mutualFundRepositoryService;

	@GetMapping("/hello3")
	public String hello3() {
		return "mutual fund service";
	}

	@GetMapping("/getAllMutualFunds")
	public ResponseEntity<List<MutualFund>> getAllMutualFunds(@RequestHeader("Authorization") String token) {

		List<MutualFund> list = null;
		if (authFeignClient.checkToken(token).isValidStatus()) {
			list = this.mutualFundRepositoryService.getAllMutualFunds();
		}
//		list = this.mutualFundRepositoryService.getAllMutualFunds();
		return new ResponseEntity<List<MutualFund>>(list,HttpStatus.OK);

	}

	@GetMapping("/getParticularMutualFundDetail/{id}")
	public ResponseEntity<MutualFund> getParticularMutualFundDetail(@RequestHeader("Authorization") String token,
			@PathVariable("id") int id) {
		MutualFund result = null;
		if (authFeignClient.checkToken(token).isValidStatus()) {

			result = this.mutualFundRepositoryService.getParticularMutualFundDetail(id);

		}
		return new ResponseEntity<MutualFund>(result,HttpStatus.OK);

	}
	
	@PostMapping("/getAllBuyMutualFund")
	public ResponseEntity<List<MutualFund>> getAllBuyMutualFund(@RequestHeader("Authorization") String token,@RequestBody PortfolioDetails portfolioDetails){
		
		List<PortfolioMutualFund> mutual_fund_list=portfolioDetails.getMutualFund();
		
		List<MutualFund> result=new ArrayList<>();
		
		if (authFeignClient.checkToken(token).isValidStatus()) {
			
			for(PortfolioMutualFund mf:mutual_fund_list) {
				
				result.add(mutualFundRepositoryService.getParticularMutualFundDetail(mf.getMutualId()));
			}
			
			
		}
		
		
		return new ResponseEntity<List<MutualFund>>(result,HttpStatus.OK);
		
		
	}
	

}
