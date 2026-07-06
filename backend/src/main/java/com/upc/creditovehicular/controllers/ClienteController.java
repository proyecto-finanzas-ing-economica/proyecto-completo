package com.upc.creditovehicular.controllers;

import com.upc.creditovehicular.dtos.ClienteDTO;
import com.upc.creditovehicular.servicios.ClienteServicio;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
  private final ClienteServicio servicio;
  public ClienteController(ClienteServicio servicio) { this.servicio = servicio; }

  @GetMapping
  public List<ClienteDTO> listar(
      @RequestHeader(value = "X-Usuario-Id", defaultValue = "1") Long usuarioId) {
    return servicio.listar(usuarioId);
  }

  @GetMapping("/{id}")
  public ClienteDTO obtener(@PathVariable Long id) {
    return servicio.obtener(id);
  }

  @PostMapping
  public ResponseEntity<ClienteDTO> registrar(
      @Valid @RequestBody ClienteDTO dto,
      @RequestHeader(value = "X-Usuario-Id", defaultValue = "1") Long usuarioId) {
    return ResponseEntity.status(HttpStatus.CREATED).body(servicio.registrar(dto, usuarioId));
  }

  @PutMapping("/{id}")
  public ClienteDTO actualizar(
      @PathVariable Long id,
      @Valid @RequestBody ClienteDTO dto,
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
