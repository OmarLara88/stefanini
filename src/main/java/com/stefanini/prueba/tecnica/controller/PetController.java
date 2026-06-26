package com.stefanini.prueba.tecnica.controller;

import com.stefanini.prueba.tecnica.model.Pet;
import com.stefanini.prueba.tecnica.model.PetRequest;
import com.stefanini.prueba.tecnica.model.PetResponse;
import com.stefanini.prueba.tecnica.service.PetService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pet")
public class PetController {
	
	private final PetService petService;
	
	public PetController(PetService petService) {
		this.petService = petService;
	}
	
	@GetMapping("/{petId}")
	public Pet getPet(@PathVariable("petId") Long idPet) {
		return petService.getPetById(idPet);
	} 
	
	@PostMapping
	public PetResponse createPet(@Valid @RequestBody PetRequest pet) {
		return petService.createPet(pet);
	}
	

}
