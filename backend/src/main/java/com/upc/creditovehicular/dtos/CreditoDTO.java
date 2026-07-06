package com.upc.creditovehicular.dtos;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CreditoDTO {
  private Long idCredito;
  private String codigo;
  @NotNull private Long clienteId;
  private String clienteNombre;
  private String clienteDocumento;
  private String clienteCorreo;
  private String clienteTelefono;
  private String clienteDireccion;
  @NotBlank private String marca;
  @NotBlank private String modelo;
  @NotNull @Min(2000) @Max(2035) private Integer anio;
  @NotBlank private String color;
  @NotBlank private String moneda;
  @NotBlank private String tipoVehiculo;
  @NotBlank private String placa;
  @NotNull @DecimalMin("1000.00") private BigDecimal valorVehiculo;
  @NotBlank private String estadoVehiculo;
  @NotBlank private String concesionario;
  private String observacion;
  @NotNull @DecimalMin("0.00") @DecimalMax("80.00") private BigDecimal porcentajeCuotaInicial;
  @NotNull @DecimalMin("0.00") private BigDecimal montoFinanciado;
  @NotNull @Min(12) @Max(84) private Integer plazoMeses;
  @NotBlank private String tipoTasa;
  @NotNull @DecimalMin("0.00") private BigDecimal tasaAnual;
  @NotBlank private String frecuenciaCapitalizacion;
  @NotBlank private String tipoGracia;
  @NotNull @Min(0) @Max(3) private Integer mesesGracia;
  @NotBlank private String metodoFinanciamiento;
  @NotNull private LocalDate fechaDesembolso;
  @NotNull @DecimalMin("0.00") private BigDecimal seguroDesgravamenMensual;
  @NotNull @DecimalMin("0.00") private BigDecimal seguroVehicularMensual;
  @NotNull @DecimalMin("0.00") private BigDecimal comisionMensual;
  @NotNull @DecimalMin("0.00") private BigDecimal gastosAdministrativos;
  @NotNull @DecimalMin("0.00") private BigDecimal otrosCargos;
  @NotBlank private String tratamientoGastosIniciales;
  @NotNull @DecimalMin("0.00") private BigDecimal valorResidual;
  @NotNull @DecimalMin("0.00") private BigDecimal tem;
  @NotNull @DecimalMin("0.00") private BigDecimal tcea;
  @NotNull @DecimalMin("0.00") private BigDecimal cuotaMensual;
  @NotBlank private String estado;
  private LocalDate fechaRegistro;

  public Long getIdCredito() { return idCredito; }
  public void setIdCredito(Long idCredito) { this.idCredito = idCredito; }
  public String getCodigo() { return codigo; }
  public void setCodigo(String codigo) { this.codigo = codigo; }
  public Long getClienteId() { return clienteId; }
  public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
  public String getClienteNombre() { return clienteNombre; }
  public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }
  public String getClienteDocumento() { return clienteDocumento; }
  public void setClienteDocumento(String clienteDocumento) { this.clienteDocumento = clienteDocumento; }
  public String getClienteCorreo() { return clienteCorreo; }
  public void setClienteCorreo(String clienteCorreo) { this.clienteCorreo = clienteCorreo; }
  public String getClienteTelefono() { return clienteTelefono; }
  public void setClienteTelefono(String clienteTelefono) { this.clienteTelefono = clienteTelefono; }
  public String getClienteDireccion() { return clienteDireccion; }
  public void setClienteDireccion(String clienteDireccion) { this.clienteDireccion = clienteDireccion; }
  public String getMarca() { return marca; }
  public void setMarca(String marca) { this.marca = marca; }
  public String getModelo() { return modelo; }
  public void setModelo(String modelo) { this.modelo = modelo; }
  public Integer getAnio() { return anio; }
  public void setAnio(Integer anio) { this.anio = anio; }
  public String getColor() { return color; }
  public void setColor(String color) { this.color = color; }
  public String getMoneda() { return moneda; }
  public void setMoneda(String moneda) { this.moneda = moneda; }
  public String getTipoVehiculo() { return tipoVehiculo; }
  public void setTipoVehiculo(String tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }
  public String getPlaca() { return placa; }
  public void setPlaca(String placa) { this.placa = placa; }
  public BigDecimal getValorVehiculo() { return valorVehiculo; }
  public void setValorVehiculo(BigDecimal valorVehiculo) { this.valorVehiculo = valorVehiculo; }
  public String getEstadoVehiculo() { return estadoVehiculo; }
  public void setEstadoVehiculo(String estadoVehiculo) { this.estadoVehiculo = estadoVehiculo; }
  public String getConcesionario() { return concesionario; }
  public void setConcesionario(String concesionario) { this.concesionario = concesionario; }
  public String getObservacion() { return observacion; }
  public void setObservacion(String observacion) { this.observacion = observacion; }
  public BigDecimal getPorcentajeCuotaInicial() { return porcentajeCuotaInicial; }
  public void setPorcentajeCuotaInicial(BigDecimal porcentajeCuotaInicial) { this.porcentajeCuotaInicial = porcentajeCuotaInicial; }
  public BigDecimal getMontoFinanciado() { return montoFinanciado; }
  public void setMontoFinanciado(BigDecimal montoFinanciado) { this.montoFinanciado = montoFinanciado; }
  public Integer getPlazoMeses() { return plazoMeses; }
  public void setPlazoMeses(Integer plazoMeses) { this.plazoMeses = plazoMeses; }
  public String getTipoTasa() { return tipoTasa; }
  public void setTipoTasa(String tipoTasa) { this.tipoTasa = tipoTasa; }
  public BigDecimal getTasaAnual() { return tasaAnual; }
  public void setTasaAnual(BigDecimal tasaAnual) { this.tasaAnual = tasaAnual; }
  public String getFrecuenciaCapitalizacion() { return frecuenciaCapitalizacion; }
  public void setFrecuenciaCapitalizacion(String frecuenciaCapitalizacion) { this.frecuenciaCapitalizacion = frecuenciaCapitalizacion; }
  public String getTipoGracia() { return tipoGracia; }
  public void setTipoGracia(String tipoGracia) { this.tipoGracia = tipoGracia; }
  public Integer getMesesGracia() { return mesesGracia; }
  public void setMesesGracia(Integer mesesGracia) { this.mesesGracia = mesesGracia; }
  public String getMetodoFinanciamiento() { return metodoFinanciamiento; }
  public void setMetodoFinanciamiento(String metodoFinanciamiento) { this.metodoFinanciamiento = metodoFinanciamiento; }
  public LocalDate getFechaDesembolso() { return fechaDesembolso; }
  public void setFechaDesembolso(LocalDate fechaDesembolso) { this.fechaDesembolso = fechaDesembolso; }
  public BigDecimal getSeguroDesgravamenMensual() { return seguroDesgravamenMensual; }
  public void setSeguroDesgravamenMensual(BigDecimal seguroDesgravamenMensual) { this.seguroDesgravamenMensual = seguroDesgravamenMensual; }
  public BigDecimal getSeguroVehicularMensual() { return seguroVehicularMensual; }
  public void setSeguroVehicularMensual(BigDecimal seguroVehicularMensual) { this.seguroVehicularMensual = seguroVehicularMensual; }
  public BigDecimal getComisionMensual() { return comisionMensual; }
  public void setComisionMensual(BigDecimal comisionMensual) { this.comisionMensual = comisionMensual; }
  public BigDecimal getGastosAdministrativos() { return gastosAdministrativos; }
  public void setGastosAdministrativos(BigDecimal gastosAdministrativos) { this.gastosAdministrativos = gastosAdministrativos; }
  public BigDecimal getOtrosCargos() { return otrosCargos; }
  public void setOtrosCargos(BigDecimal otrosCargos) { this.otrosCargos = otrosCargos; }
  public String getTratamientoGastosIniciales() { return tratamientoGastosIniciales; }
  public void setTratamientoGastosIniciales(String tratamientoGastosIniciales) { this.tratamientoGastosIniciales = tratamientoGastosIniciales; }
  public BigDecimal getValorResidual() { return valorResidual; }
  public void setValorResidual(BigDecimal valorResidual) { this.valorResidual = valorResidual; }
  public BigDecimal getTem() { return tem; }
  public void setTem(BigDecimal tem) { this.tem = tem; }
  public BigDecimal getTcea() { return tcea; }
  public void setTcea(BigDecimal tcea) { this.tcea = tcea; }
  public BigDecimal getCuotaMensual() { return cuotaMensual; }
  public void setCuotaMensual(BigDecimal cuotaMensual) { this.cuotaMensual = cuotaMensual; }
  public String getEstado() { return estado; }
  public void setEstado(String estado) { this.estado = estado; }
  public LocalDate getFechaRegistro() { return fechaRegistro; }
  public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
