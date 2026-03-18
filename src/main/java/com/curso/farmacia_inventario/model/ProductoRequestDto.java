package com.curso.farmacia_inventario.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;


@JsonPropertyOrder({ "nombre", "precioBase", "tipoIva", "stock", "requiereReceta" })
public class ProductoRequestDto {
	@NotBlank
	public String nombre;

	@Min(0)
	public double precioBase;

	@Min(0)
	public double tipoIva;

	@Min(0)
	public int stock;

	public boolean requiereReceta;

}
