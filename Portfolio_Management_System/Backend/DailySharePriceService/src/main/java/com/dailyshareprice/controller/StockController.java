package com.dailyshareprice.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dailyshareprice.feignclient.AuthFeignClient;
import com.dailyshareprice.modal.PortfolioDetails;
import com.dailyshareprice.modal.PortfolioStock;
import com.dailyshareprice.modal.Stock;
import com.dailyshareprice.service.StockRepositoryServiceImplementation;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@CrossOrigin
public class StockController {

	@Autowired
	private AuthFeignClient authFeignClient;
	
	@Autowired
	private StockRepositoryServiceImplementation stoImplementation;

	@GetMapping("/hello1")
	public String hello() {
		return "hello daily share service ";
	}

	@GetMapping("/getAllStock")
	public ResponseEntity<List<Stock>> getAllStock(@RequestHeader("Authorization") String token) {

		List<Stock> allStock = null;
		if (authFeignClient.checkToken(token).isValidStatus()) {
			allStock = stoImplementation.getAllStock();
			return new ResponseEntity<List<Stock>>(allStock,HttpStatus.OK);
		}
//		return new ResponseEntity<List<Stock>>(allStock,HttpStatus.NOT_FOUND);
//		allStock = stoImplementation.getAllStock();
		return new ResponseEntity<List<Stock>>(allStock,HttpStatus.OK);
	}

	@GetMapping(value = "/getParticularStock/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Stock> getParticularStockDetail(@RequestHeader("Authorization") String token, @PathVariable int id) {

		if (authFeignClient.checkToken(token).isValidStatus()) {

			return new ResponseEntity<Stock>(stoImplementation.getParticularStock(id),HttpStatus.OK);

		}
		return new ResponseEntity<Stock>(new Stock(),HttpStatus.NOT_FOUND);
	}

	
	@PostMapping(value = "/getAllBuyStock")
	public ResponseEntity<List<Stock>> getAllBuyStock(@RequestHeader("Authorization") String token,
			@RequestBody PortfolioDetails portfolioDetails) {
		System.out.println("------>"+portfolioDetails);
		List<PortfolioStock> stock_list = portfolioDetails.getStock();

		System.out.println(stock_list);
		List<Stock> result = new ArrayList<>();

		if (authFeignClient.checkToken(token).isValidStatus()) {
			System.out.println("------+++");
			for (PortfolioStock stock : stock_list) {

				result.add(stoImplementation.getParticularStock(stock.getStockId()));

			}

		}
		return new ResponseEntity<List<Stock>>(result,HttpStatus.OK);
		

	}


}
