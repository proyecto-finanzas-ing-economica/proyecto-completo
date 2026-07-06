package com.upc.creditovehicular.dtos;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PagoDTO {
  private Long idPago;
  @NotNull private Long creditoId;
  @NotNull @Min(1) private Integer numeroCuota;
  @NotNull private LocalDate fechaPago;
  @NotNull @DecimalMin("0.01") private BigDecimal montoPagado;
  @NotBlank private String medioPago;
  @NotBlank private String codigoOperacion;
  @NotBlank private String estado;
  private String observacion;

  public Long getIdPago() { return idPago; }
  public void setIdPago(Long idPago) { this.idPago = idPago; }
  public Long getCreditoId() { return creditoId; }
  public void setCreditoId(Long creditoId) { this.creditoId = creditoId; }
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
