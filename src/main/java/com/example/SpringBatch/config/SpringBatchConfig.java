package com.example.SpringBatch.config;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.batch.infrastructure.item.database.JpaPagingItemReader;
import org.springframework.batch.infrastructure.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.example.SpringBatch.dto.ProcessedProvider;
import com.example.SpringBatch.dto.ProviderDto;
import com.example.SpringBatch.processor.ProviderProcessor;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableBatchProcessing
public class SpringBatchConfig {

	@Bean
	public JpaPagingItemReader<ProviderDto> reader(EntityManagerFactory emf) {
		return new JpaPagingItemReaderBuilder<ProviderDto>().entityManagerFactory(emf).name("JpaReader1")
				.queryString("select * from providers p where p.status = PENDING").pageSize(2).build();
	}

	@Bean
	public JpaItemWriter<ProcessedProvider> writer(EntityManagerFactory emf) {
		JpaItemWriter<ProcessedProvider> writer = new JpaItemWriter<ProcessedProvider>(emf);

		return writer;

	}

	@Bean
	public Step step(PlatformTransactionManager ptm, JobRepository jobRepository,
			JpaPagingItemReader<ProviderDto> itemReader, JpaItemWriter<ProcessedProvider> itemWriter,
			ProviderProcessor processor) {
		return new StepBuilder("step1", jobRepository).<ProviderDto, ProcessedProvider>chunk(2, ptm).reader(itemReader)
				.processor(processor).writer(itemWriter).faultTolerant().skip(Exception.class).skipLimit(10).build();

	}

	@Bean
	public Job job(JobRepository jobRepository, Step step) {
		return new JobBuilder("processJob", jobRepository).start(step).build();
	}

}
