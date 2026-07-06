package com.upc.creditovehicular.controllers;

import com.upc.creditovehicular.dtos.CreditoDTO;
import com.upc.creditovehicular.servicios.CreditoServicio;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/creditos")
public class CreditoController {
  private final CreditoServicio servicio;
  public CreditoController(CreditoServicio servicio) { this.servicio = servicio; }

  @GetMapping
  public List<CreditoDTO> listar(
      @RequestParam(required = false) Long clienteId,
      @RequestHeader(value = "X-Usuario-Id", defaultValue = "1") Long usuarioId) {
    return clienteId == null
        ? servicio.listar(usuarioId)
        : servicio.listarPorCliente(clienteId, usuarioId);
  }

  @GetMapping("/{id}")
  public CreditoDTO obtener(@PathVariable Long id) {
    return servicio.obtener(id);
  }

  @PostMapping
  public ResponseEntity<CreditoDTO> registrar(
      @Valid @RequestBody CreditoDTO dto,
      @RequestHeader(value = "X-Usuario-Id", defaultValue = "1") Long usuarioId) {
    return ResponseEntity.status(HttpStatus.CREATED).body(servicio.registrar(dto, usuarioId));
  }

  @PutMapping("/{id}")
  public CreditoDTO actualizar(
      @PathVariable Long id,
      @Valid @RequestBody CreditoDTO dto,
      @RequestHeader(value = "X-Usuario-Id", defaultValue = "1") Long usuarioId) {
    return servicio.actualizar(id, dto, usuarioId);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(
      @PathVariable Long id,
      @RequestHeader(value = "X-Usuario-Id", defaultValue = "1") Long usuarioId) {
    servicio.eliminar(id, usuarioId);
    return ResponseEntity.noContent().build();
  }
}
