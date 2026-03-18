package com.curso.farmacia_inventario.controller;

import com.curso.farmacia_inventario.model.MultiplicarRequestDto;
import com.curso.farmacia_inventario.model.ProductoRequestDto;
import com.curso.farmacia_inventario.model.ProductoResponseDto;
import com.curso.farmacia_inventario.service.ProductoService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

  private final ProductoService service;

  public ProductoController(ProductoService service) {
    this.service = service;
  }

  @PutMapping("/{codigo}")
  public void put(@PathVariable String codigo, @Valid @RequestBody ProductoRequestDto dto) throws Exception {
    service.registrar(codigo, dto);
  }
  
  @GetMapping("/{codigo}")
  public ResponseEntity<ProductoResponseDto> get(@PathVariable String codigo) throws Exception {
    var out = service.obtener(codigo);
    if (out == null) return ResponseEntity.notFound().build();
    return ResponseEntity.ok(out);
  }
  
  @PutMapping("/mult/{codigo}")
  public void put(@PathVariable String codigo, @RequestBody MultiplicarRequestDto dto) throws Exception {
    service.multiplicar(dto);
  }


}
