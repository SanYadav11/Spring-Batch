package com.example.SpringBatch.service;

import org.springframework.stereotype.Service;

import com.example.SpringBatch.dto.ProviderDto;
import com.example.SpringBatch.repo.ProviderRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProviderService {
	private final ProviderRepo providerRepo;
	
	public void save(ProviderDto dto) {
		
		providerRepo.save(dto);
		
	}
	

}
