package com.example.SpringBatch.dto;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Entity
@Table(name = "processed_providers")
public class ProcessedProvider {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String id;
	private String name;
	private String phone;
	private String email;
	private String serviceType;
	private String city;
	private String state;
	private String pinCode;
	private String status;

}
