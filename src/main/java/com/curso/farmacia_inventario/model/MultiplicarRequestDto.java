package com.curso.farmacia_inventario.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "a", "b"})
public class MultiplicarRequestDto {
	
		
		public double a;

		public double b;

	

}
