package com.upc.creditovehicular.entidades;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "creditos")
public class Credito {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_credito") private Long idCredito;
  @Column(nullable = false, length = 15, unique = true) private String codigo;
  @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "cliente_id", nullable = false) private Cliente cliente;
  @Column(nullable = false, length = 50) private String marca;
  @Column(nullable = false, length = 70) private String modelo;
  @Column(nullable = false) private Integer anio;
  @Column(nullable = false, length = 30) private String color;
  @Column(nullable = false, length = 3) private String moneda;
  @Column(name = "tipo_vehiculo", nullable = false, length = 30) private String tipoVehiculo;
  @Column(nullable = false, length = 12) private String placa;
  @Column(name = "valor_vehiculo", nullable = false, precision = 14, scale = 2) private BigDecimal valorVehiculo;
  @Column(name = "estado_vehiculo", nullable = false, length = 20) private String estadoVehiculo;
  @Column(nullable = false, length = 100) private String concesionario;
  @Column(length = 300) private String observacion;
  @Column(name = "porcentaje_cuota_inicial", nullable = false, precision = 6, scale = 2) private BigDecimal porcentajeCuotaInicial;
  @Column(name = "monto_financiado", nullable = false, precision = 14, scale = 2) private BigDecimal montoFinanciado;
  @Column(name = "plazo_meses", nullable = false) private Integer plazoMeses;
  @Column(name = "tipo_tasa", nullable = false, length = 40) private String tipoTasa;
  @Column(name = "tasa_anual", nullable = false, precision = 8, scale = 4) private BigDecimal tasaAnual;
  @Column(name = "frecuencia_capitalizacion", nullable = false, length = 30) private String frecuenciaCapitalizacion;
  @Column(name = "tipo_gracia", nullable = false, length = 20) private String tipoGracia;
  @Column(name = "meses_gracia", nullable = false) private Integer mesesGracia;
  @Column(name = "metodo_financiamiento", nullable = false, length = 60) private String metodoFinanciamiento;
  @Column(name = "fecha_desembolso", nullable = false) private LocalDate fechaDesembolso;
  @Column(name = "seguro_desgravamen_mensual", nullable = false, precision = 7, scale = 4) private BigDecimal seguroDesgravamenMensual;
  @Column(name = "seguro_vehicular_mensual", nullable = false, precision = 7, scale = 4) private BigDecimal seguroVehicularMensual;
  @Column(name = "comision_mensual", nullable = false, precision = 7, scale = 4) private BigDecimal comisionMensual;
  @Column(name = "gastos_administrativos", nullable = false, precision = 12, scale = 2) private BigDecimal gastosAdministrativos;
  @Column(name = "otros_cargos", nullable = false, precision = 12, scale = 2) private BigDecimal otrosCargos;
  @Column(name = "tratamiento_gastos_iniciales", nullable = false, length = 30) private String tratamientoGastosIniciales;
  @Column(name = "valor_residual", nullable = false, precision = 14, scale = 2) private BigDecimal valorResidual;
  @Column(nullable = false, precision = 8, scale = 4) private BigDecimal tem;
  @Column(nullable = false, precision = 8, scale = 4) private BigDecimal tcea;
  @Column(name = "cuota_mensual", nullable = false, precision = 14, scale = 2) private BigDecimal cuotaMensual;
  @Column(nullable = false, length = 20) private String estado;
  @Column(name = "fecha_registro", nullable = false) private LocalDate fechaRegistro;
  @Column(name = "usuario_id", nullable = false) private Long usuarioId;
  @OneToMany(mappedBy = "credito", cascade = CascadeType.ALL, orphanRemoval = true) private List<Pago> pagos = new ArrayList<>();

  public Long getIdCredito() { return idCredito; }
  public void setIdCredito(Long idCredito) { this.idCredito = idCredito; }
  public String getCodigo() { return codigo; }
  public void setCodigo(String codigo) { this.codigo = codigo; }
  public Cliente getCliente() { return cliente; }
  public void setCliente(Cliente cliente) { this.cliente = cliente; }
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
  public Long getUsuarioId() { return usuarioId; }
  public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
  public List<Pago> getPagos() { return pagos; }
  public void setPagos(List<Pago> pagos) { this.pagos = pagos; }
}
