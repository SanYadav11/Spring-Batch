package com.example.SpringBatch.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SpringBatch.dto.ProviderDto;

public interface ProviderRepo extends JpaRepository<ProviderDto, String> {
	

}
