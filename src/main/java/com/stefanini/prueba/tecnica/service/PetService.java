package com.stefanini.prueba.tecnica.service;

import com.stefanini.prueba.tecnica.integration.PetApiClient;
import com.stefanini.prueba.tecnica.model.Pet;
import com.stefanini.prueba.tecnica.model.PetRequest;
import com.stefanini.prueba.tecnica.model.PetResponse;

import java.time.LocalDateTime;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PetService {
	
	private static final Logger logger = LoggerFactory.getLogger(PetService.class);
	
	private final PetApiClient petApiClient;	
	
	public PetService(PetApiClient petApiClient) {
		this.petApiClient = petApiClient;
	}
	
	public Pet getPetById(Long idPet) {
		Pet pet = petApiClient.getPetFromClientApi(idPet);
		logger.info("Mascota: id-{}, name-{}, status-{} ",
				pet.getId(), pet.getName(), pet.getStatus());
		return pet;
	}
	
	public PetResponse createPet(PetRequest pet) {
		
		String transactionId = UUID.randomUUID().toString();
		PetResponse response = petApiClient.savePetFromClientApi(pet);
		response.setTransactionId(transactionId);
		response.setDateCreated(LocalDateTime.now());
		
		logger.info("Respuesta Pet: transacionId-{}, dateCreated-{}, name-{}, status-{}",
				response.getTransactionId(),
				response.getDateCreated(),
				response.getName(),
				response.getStatus());
		
		return response;
	}

}
