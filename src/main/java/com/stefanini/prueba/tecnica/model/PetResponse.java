package com.stefanini.prueba.tecnica.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetResponse {
	private String transactionId;
	private LocalDateTime dateCreated;
	private String name;
	private String status;

}
