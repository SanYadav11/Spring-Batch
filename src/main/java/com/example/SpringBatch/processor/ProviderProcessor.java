package com.example.SpringBatch.processor;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

import com.example.SpringBatch.dto.ProcessedProvider;
import com.example.SpringBatch.dto.ProviderDto;

public class ProviderProcessor implements ItemProcessor<ProviderDto, ProcessedProvider> {

	@Override
	public @Nullable ProcessedProvider process(ProviderDto item) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
