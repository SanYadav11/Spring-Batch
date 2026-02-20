package com.example.SpringBatch.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.example.SpringBatch.dto.ProviderDto;
import com.example.SpringBatch.service.ProviderService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProviderListener {
	
	private final ProviderService providerService;
	private final KafkaTemplate<String, ProviderDto> kafkaTemplate;
	
	
	@KafkaListener(topics = "provider-topic", groupId = "group1")
	public void consume(ProviderDto dto) {
		try {
			providerService.save(dto);

		}catch (Exception e) {
			kafkaTemplate.send("provider-dlt", dto);
		}
		
	}

}
