package com.curso.farmacia_inventario.service;

import com.curso.farmacia_inventario.model.MultiplicarRequestDto;
import com.curso.farmacia_inventario.model.ProductoRequestDto;
import com.curso.farmacia_inventario.model.ProductoResponseDto;
import com.curso.farmacia_inventario.persistence.ProductoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.acing.multiplicar.Multiplicar;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class ProductoService {
  private final ObjectMapper mapper = new ObjectMapper();
  private static final Logger log = LoggerFactory.getLogger(ProductoService.class);
  private final ProductoRepository repo;
  
  public ProductoService(ProductoRepository repo) {
	    this.repo = repo;
	  }


  public void registrar(String codigo, ProductoRequestDto dto) throws Exception {
	  String json = mapper.writeValueAsString(dto);
	  log.info("Entrada PUT codigo={} payload={}", codigo, json);
	  repo.upsert(codigo, dto);
	  log.info("Persistido producto codigo={}", codigo);

  }
  
  public ProductoResponseDto obtener(String codigo) throws Exception {
	  var dto = repo.findByCodigo(codigo);
	  if (dto == null) return null;

	  log.info("Leido de DB codigo={} nombre={} base={} iva={}", codigo, dto.nombre, dto.precioBase, dto.tipoIva);

	  ProductoResponseDto out = new ProductoResponseDto();
	  out.codigo = codigo;
	  out.nombre = dto.nombre;
	  out.precioBase = dto.precioBase;
	  out.iva = (int)Math.round(dto.tipoIva * 100) + "%";
	  out.precioFinal = calcularPrecioFinal(dto.precioBase, dto.tipoIva);
	  out.stock = dto.stock;

	  return out;
	}
  
  double calcularPrecioFinal(double precioBase, double tipoIva) {
	  return precioBase * (1.0 + tipoIva);
	}
  
  public double multiplicar(MultiplicarRequestDto dto) { 
	  double resultado = Multiplicar.multiplicar(dto.a, dto.b);
	  System.out.println(resultado);
	  return resultado;
  }


}
