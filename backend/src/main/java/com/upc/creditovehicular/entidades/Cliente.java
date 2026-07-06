package com.upc.creditovehicular.entidades;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes", uniqueConstraints = {
    @UniqueConstraint(name = "uk_cliente_doc_usuario",   columnNames = {"numero_documento", "usuario_id"}),
    @UniqueConstraint(name = "uk_cliente_correo_usuario", columnNames = {"correo", "usuario_id"})
})
public class Cliente {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_cliente") private Long idCliente;
  @Column(nullable = false, length = 12) private String codigo;
  @Column(nullable = false, length = 80) private String nombres;
  @Column(name = "apellido_paterno", nullable = false, length = 60) private String apellidoPaterno;
  @Column(name = "apellido_materno", nullable = false, length = 60) private String apellidoMaterno;
  @Column(name = "tipo_documento", nullable = false, length = 10) private String tipoDocumento;
  @Column(name = "numero_documento", nullable = false, length = 11) private String numeroDocumento;
  @Column(name = "fecha_nacimiento") private LocalDate fechaNacimiento;
  @Column(nullable = false, length = 120) private String correo;
  @Column(nullable = false, length = 9) private String telefono;
  @Column(nullable = false, length = 180) private String direccion;
  @Column(nullable = false, length = 70) private String distrito;
  @Column(nullable = false, length = 70) private String provincia;
  @Column(nullable = false, length = 70) private String departamento;
  @Column(nullable = false, length = 20) private String estado;
  @Column(name = "fecha_registro", nullable = false) private LocalDate fechaRegistro;
  @Column(name = "usuario_id", nullable = false) private Long usuarioId;
  @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Credito> creditos = new ArrayList<>();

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
  public Long getUsuarioId() { return usuarioId; }
  public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
  public List<Credito> getCreditos() { return creditos; }
  public void setCreditos(List<Credito> creditos) { this.creditos = creditos; }
}
