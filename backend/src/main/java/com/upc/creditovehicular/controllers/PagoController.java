package com.upc.creditovehicular.controllers;

import com.upc.creditovehicular.dtos.PagoDTO;
import com.upc.creditovehicular.servicios.PagoServicio;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {
  private final PagoServicio servicio;
  public PagoController(PagoServicio servicio) { this.servicio = servicio; }
  @GetMapping public List<PagoDTO> listar(
      @RequestHeader(value = "X-Usuario-Id", defaultValue = "1") Long usuarioId) {
    return servicio.listar(usuarioId);
  }
  @GetMapping("/{id}") public PagoDTO obtener(@PathVariable Long id) { return servicio.obtener(id); }
  @GetMapping("/credito/{creditoId}") public List<PagoDTO> listarPorCredito(@PathVariable Long creditoId) { return servicio.listarPorCredito(creditoId); }
  @PostMapping public ResponseEntity<PagoDTO> registrar(@Valid @RequestBody PagoDTO dto) { return ResponseEntity.status(HttpStatus.CREATED).body(servicio.registrar(dto)); }
  @PutMapping("/{id}") public PagoDTO actualizar(@PathVariable Long id, @Valid @RequestBody PagoDTO dto) { return servicio.actualizar(id, dto); }
  @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { servicio.eliminar(id); return ResponseEntity.noContent().build(); }
}
