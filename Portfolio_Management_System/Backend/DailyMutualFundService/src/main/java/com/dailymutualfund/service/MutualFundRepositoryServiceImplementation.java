package com.dailymutualfund.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dailymutualfund.modal.MutualFund;
import com.dailymutualfund.repository.MutualFundRepository;

@Service
public class MutualFundRepositoryServiceImplementation implements MutualFundRepositoryService {

	@Autowired
	private MutualFundRepository mutualFundRepository;
	
	
	
	public MutualFundRepositoryServiceImplementation(MutualFundRepository mutualFundRepository) {
		super();
		this.mutualFundRepository = mutualFundRepository;
	}

	@Override
	public List<MutualFund> getAllMutualFunds() {
		// TODO Auto-generated method stub
		return this.mutualFundRepository.findAll();
	}

	@Override
	public MutualFund getParticularMutualFundDetail(int id) {
		// TODO Auto-generated method stub
		return this.mutualFundRepository.findById(id);
	}

}
