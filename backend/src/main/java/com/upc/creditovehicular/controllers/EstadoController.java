package com.upc.creditovehicular.controllers;

import com.upc.creditovehicular.repositorios.ClienteRepositorio;
import com.upc.creditovehicular.repositorios.CreditoRepositorio;
import com.upc.creditovehicular.repositorios.PagoRepositorio;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EstadoController {
  private final ClienteRepositorio clienteRepositorio;
  private final CreditoRepositorio creditoRepositorio;
  private final PagoRepositorio pagoRepositorio;

  public EstadoController(ClienteRepositorio clienteRepositorio, CreditoRepositorio creditoRepositorio, PagoRepositorio pagoRepositorio) {
    this.clienteRepositorio = clienteRepositorio;
    this.creditoRepositorio = creditoRepositorio;
    this.pagoRepositorio = pagoRepositorio;
  }

  @GetMapping("/estado")
  public Map<String, Object> estado() {
    Map<String, Object> respuesta = new LinkedHashMap<>();
    respuesta.put("estado", "OK");
    respuesta.put("aplicacion", "Compra Inteligente");
    respuesta.put("clientes", clienteRepositorio.count());
    respuesta.put("creditos", creditoRepositorio.count());
    respuesta.put("pagos", pagoRepositorio.count());
    return respuesta;
  }
}
