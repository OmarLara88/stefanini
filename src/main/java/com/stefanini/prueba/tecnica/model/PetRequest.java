package com.stefanini.prueba.tecnica.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetRequest {
	
	@NotNull(message = "El id es obligatorio")
	private Long id;
	@NotBlank(message = "El nombre es obligatorio")
	private String name;
	@NotBlank(message = "El estatus es obligatorio")
	private String status;

}
