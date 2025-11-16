package com.calculatenetworth.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.calculatenetworth.dto.ValidatingDTO;
import com.calculatenetworth.feignclient.AuthFeignClient;
import com.calculatenetworth.feignclient.DailyMutualFundFeignClient;
import com.calculatenetworth.feignclient.DailySharePriceServiceFeignClient;
import com.calculatenetworth.modal.MutualFund;
import com.calculatenetworth.modal.PortfolioDetails;
import com.calculatenetworth.modal.PortfolioMutualFund;
import com.calculatenetworth.modal.PortfolioStock;
import com.calculatenetworth.modal.Response;
import com.calculatenetworth.modal.Stock;
import com.calculatenetworth.service.PortfolioServiceImplementation;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@CrossOrigin
public class PortfolioController {
	
	@Autowired
	private PortfolioServiceImplementation portfolioServiceImplementation;

	@Autowired
	private AuthFeignClient authFeignClient;

	@Autowired
	private DailyMutualFundFeignClient dailyMutualFundFeignClient;

	@Autowired
	private DailySharePriceServiceFeignClient dailySharePriceServiceFeignClient;

	@GetMapping("/hello4")
	public String check() {
		return "Portofolio Service";
	}

	@GetMapping(value = "/getPortfolioDetails", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<PortfolioDetails> getPortfolioDetails(@RequestHeader("Authorization") String token) {

		int userId=authFeignClient.checkToken(token).getId();
//		int userId=104;
		System.out.println(userId);

		log.info("finding portfolio by id...");
		List<PortfolioStock> stock = portfolioServiceImplementation.getAllStock(userId);
		List<PortfolioMutualFund> mutualFund = portfolioServiceImplementation.getAllMutualFund(userId);

		PortfolioDetails portfolioDetails = new PortfolioDetails(stock, mutualFund);
		
		List<Stock> stock_list = (dailySharePriceServiceFeignClient.getAllBuyStock(token, portfolioDetails));
		List<MutualFund> mutual_fund = dailyMutualFundFeignClient.getAllBuyMutualFund(token, portfolioDetails);
		
		System.out.println("stock: " + stock_list);
		System.out.println("mutual fund: " + mutual_fund);

		double networth = 0.0;
		

		// Calculating total cost of stocks
		
		
		for(int i=0;i<stock.size();i++) {
			networth+=(stock_list.get(i).getStockValue()*stock.get(i).getStockCount());
		}

//		for (Stock s : stock_list) { 
//			
//			networth += s.getStockValue();
//		}

		// Calculating total cost of mutual funds

		for (MutualFund mf : mutual_fund) {
			networth += mf.getMutualFundValue();
		}

		portfolioDetails.setNetworth(networth);
		
		return new ResponseEntity<PortfolioDetails>(portfolioDetails,HttpStatus.OK);

	}
	
	@DeleteMapping("/sellAssist/stock/{stockId}/{sellCount}")
	public ResponseEntity<Response> sellStockAssist(@RequestHeader("Authorization") String token,@PathVariable("stockId") int stockId,@PathVariable("sellCount") int stockCount){
		
		Response res = new Response();
		ValidatingDTO dto=authFeignClient.checkToken(token);
		if(dto.isValidStatus()) {
			List<PortfolioStock> stock = portfolioServiceImplementation.getAllStock(dto.getId());
			
			for(PortfolioStock ps:stock) {
				if(ps.getStockId()==stockId) {
					portfolioServiceImplementation.deleteStock(ps.getId(),stockCount);
					break;
				}
			}

			
			res.setStatus("Completed");
			return new ResponseEntity<Response>(res,HttpStatus.OK);
		}
		else {
			res.setStatus("Error");
			return new ResponseEntity<Response>(res,HttpStatus.UNAUTHORIZED);
		}
		
		
	}
	
	
	@DeleteMapping("/sellAssist/mutualfund/{mutualFundId}")
	public ResponseEntity<String> sellMutualFundAssist(@RequestHeader("Authorization") String token,@PathVariable int mutualFundId){
		
		if(authFeignClient.checkToken(token).isValidStatus()) {
			System.out.println(mutualFundId+"---------");
			portfolioServiceImplementation.deleteMutualFund(mutualFundId);
			
			return new ResponseEntity<String>("Completed",HttpStatus.OK);
		}
		else {
			return new ResponseEntity<String>("Error",HttpStatus.UNAUTHORIZED);
		}
		
		
	}

}
