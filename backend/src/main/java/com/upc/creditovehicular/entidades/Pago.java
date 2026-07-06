package com.upc.creditovehicular.entidades;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pagos")
public class Pago {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_pago") private Long idPago;
  @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "credito_id", nullable = false) private Credito credito;
  @Column(name = "numero_cuota", nullable = false) private Integer numeroCuota;
  @Column(name = "fecha_pago", nullable = false) private LocalDate fechaPago;
  @Column(name = "monto_pagado", nullable = false, precision = 14, scale = 2) private BigDecimal montoPagado;
  @Column(name = "medio_pago", nullable = false, length = 30) private String medioPago;
  @Column(name = "codigo_operacion", nullable = false, length = 50) private String codigoOperacion;
  @Column(nullable = false, length = 20) private String estado;
  @Column(length = 300) private String observacion;

  public Long getIdPago() { return idPago; }
  public void setIdPago(Long idPago) { this.idPago = idPago; }
  public Credito getCredito() { return credito; }
  public void setCredito(Credito credito) { this.credito = credito; }
  public Integer getNumeroCuota() { return numeroCuota; }
  public void setNumeroCuota(Integer numeroCuota) { this.numeroCuota = numeroCuota; }
  public LocalDate getFechaPago() { return fechaPago; }
  public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }
  public BigDecimal getMontoPagado() { return montoPagado; }
  public void setMontoPagado(BigDecimal montoPagado) { this.montoPagado = montoPagado; }
  public String getMedioPago() { return medioPago; }
  public void setMedioPago(String medioPago) { this.medioPago = medioPago; }
  public String getCodigoOperacion() { return codigoOperacion; }
  public void setCodigoOperacion(String codigoOperacion) { this.codigoOperacion = codigoOperacion; }
  public String getEstado() { return estado; }
  public void setEstado(String estado) { this.estado = estado; }
  public String getObservacion() { return observacion; }
  public void setObservacion(String observacion) { this.observacion = observacion; }
}
