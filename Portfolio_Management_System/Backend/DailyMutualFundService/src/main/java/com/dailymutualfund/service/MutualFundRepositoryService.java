package com.dailymutualfund.service;

import java.util.List;

import com.dailymutualfund.modal.MutualFund;

public interface MutualFundRepositoryService {

	List<MutualFund> getAllMutualFunds();
	MutualFund getParticularMutualFundDetail(int id);
	
}
