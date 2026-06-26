package com.stefanini.prueba.tecnica.integration;

import com.stefanini.prueba.tecnica.model.Pet;
import com.stefanini.prueba.tecnica.model.PetRequest;
import com.stefanini.prueba.tecnica.model.PetResponse;
import com.stefanini.prueba.tecnica.service.PetService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PetApiClient {
	
	private static final Logger logger = LoggerFactory.getLogger(PetApiClient.class);
	
	private final RestTemplate restTemplate = new RestTemplate();
	
	@Value("${external.api.pet.getPetById}")
	private String urlGetPetById;
	
	@Value("${external.api.pet.createPet}")
	private String urlCreatePet;	
	
	public Pet getPetFromClientApi(Long idPet) {
		logger.info("idPet {}", idPet);
		String url = urlGetPetById + idPet;
		return restTemplate.getForObject(url, Pet.class, idPet);
	}	
	
	public PetResponse savePetFromClientApi(PetRequest pet) {
		return restTemplate.postForObject(urlCreatePet, pet, PetResponse.class);
		
	}

}
