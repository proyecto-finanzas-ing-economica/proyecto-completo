package com.upc.creditovehicular.dtos;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class ClienteDTO {
  private Long idCliente;
  private String codigo;
  @NotBlank private String nombres;
  @NotBlank private String apellidoPaterno;
  @NotBlank private String apellidoMaterno;
  @NotBlank private String tipoDocumento;
  @NotBlank @Pattern(regexp = "\\d{8,11}", message = "El documento debe tener entre 8 y 11 dígitos") private String numeroDocumento;
  @NotNull private LocalDate fechaNacimiento;
  @NotBlank @Email private String correo;
  @NotBlank @Pattern(regexp = "\\d{9}", message = "El teléfono debe tener 9 dígitos") private String telefono;
  @NotBlank private String direccion;
  @NotBlank private String distrito;
  @NotBlank private String provincia;
  @NotBlank private String departamento;
  @NotBlank private String estado;
  private LocalDate fechaRegistro;
  private Integer creditosAsociados;

  public Long getIdCliente() { return idCliente; }
  public void setIdCliente(Long idCliente) { this.idCliente = idCliente; }
  public String getCodigo() { return codigo; }
  public void setCodigo(String codigo) { this.codigo = codigo; }
  public String getNombres() { return nombres; }
  public void setNombres(String nombres) { this.nombres = nombres; }
  public String getApellidoPaterno() { return apellidoPaterno; }
  public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno = apellidoPaterno; }
  public String getApellidoMaterno() { return apellidoMaterno; }
  public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno = apellidoMaterno; }
  public String getTipoDocumento() { return tipoDocumento; }
  public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }
  public String getNumeroDocumento() { return numeroDocumento; }
  public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }
  public LocalDate getFechaNacimiento() { return fechaNacimiento; }
  public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
  public String getCorreo() { return correo; }
  public void setCorreo(String correo) { this.correo = correo; }
  public String getTelefono() { return telefono; }
  public void setTelefono(String telefono) { this.telefono = telefono; }
  public String getDireccion() { return direccion; }
  public void setDireccion(String direccion) { this.direccion = direccion; }
  public String getDistrito() { return distrito; }
  public void setDistrito(String distrito) { this.distrito = distrito; }
  public String getProvincia() { return provincia; }
  public void setProvincia(String provincia) { this.provincia = provincia; }
  public String getDepartamento() { return departamento; }
  public void setDepartamento(String departamento) { this.departamento = departamento; }
  public String getEstado() { return estado; }
  public void setEstado(String estado) { this.estado = estado; }
  public LocalDate getFechaRegistro() { return fechaRegistro; }
  public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
  public Integer getCreditosAsociados() { return creditosAsociados; }
  public void setCreditosAsociados(Integer creditosAsociados) { this.creditosAsociados = creditosAsociados; }
}
