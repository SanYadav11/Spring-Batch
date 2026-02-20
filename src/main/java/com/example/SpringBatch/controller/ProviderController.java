package com.example.SpringBatch.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringBatch.dto.ProviderDto;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/providers")
@RequiredArgsConstructor
public class ProviderController {
	
	@Autowired
	private final KafkaTemplate<String, ProviderDto> kafkaTemplate;
	
	@PostMapping("/data")
	public void loadProvider(ProviderDto dto ) {
		kafkaTemplate.send("provider-topic", dto);
		
	}

}
