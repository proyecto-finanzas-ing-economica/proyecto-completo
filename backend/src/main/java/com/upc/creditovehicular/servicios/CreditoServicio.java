package com.upc.creditovehicular.servicios;

import com.upc.creditovehicular.dtos.CreditoDTO;
import com.upc.creditovehicular.entidades.Cliente;
import com.upc.creditovehicular.entidades.Credito;
import com.upc.creditovehicular.exceptions.RecursoNoEncontradoException;
import com.upc.creditovehicular.exceptions.ReglaNegocioException;
import com.upc.creditovehicular.repositorios.CreditoRepositorio;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class CreditoServicio {
  private final CreditoRepositorio repositorio;
  private final ClienteServicio clienteServicio;
  private final ModelMapper mapper;
  public CreditoServicio(CreditoRepositorio repositorio, ClienteServicio clienteServicio, ModelMapper mapper) { this.repositorio = repositorio; this.clienteServicio = clienteServicio; this.mapper = mapper; }

  @Transactional(readOnly = true)
  public List<CreditoDTO> listar(Long usuarioId) {
    return repositorio.findByUsuarioId(usuarioId).stream().map(this::aDTO).toList();
  }

  @Transactional(readOnly = true)
  public List<CreditoDTO> listarPorCliente(Long clienteId, Long usuarioId) {
    return repositorio.findByClienteIdClienteAndUsuarioId(clienteId, usuarioId).stream().map(this::aDTO).toList();
  }

  @Transactional(readOnly = true)
  public CreditoDTO obtener(Long id) { return aDTO(buscarEntidad(id)); }

  @Transactional
  public CreditoDTO registrar(CreditoDTO dto, Long usuarioId) {
    Credito credito = mapper.map(dto, Credito.class);
    credito.setIdCredito(null);
    credito.setUsuarioId(usuarioId);
    credito.setCliente(clienteServicio.buscarEntidad(dto.getClienteId()));
    credito.setCodigo(dto.getCodigo() == null || dto.getCodigo().isBlank()
        ? String.format("CR-%05d", 78 + repositorio.count())
        : dto.getCodigo());
    credito.setFechaRegistro(dto.getFechaRegistro() == null ? LocalDate.now() : dto.getFechaRegistro());
    return aDTO(repositorio.save(credito));
  }

  @Transactional
  public CreditoDTO actualizar(Long id, CreditoDTO dto, Long usuarioId) {
    Credito actual = buscarEntidad(id);
    if (!actual.getUsuarioId().equals(usuarioId))
      throw new ReglaNegocioException("No tienes permiso para modificar este crédito");
    String codigo = actual.getCodigo();
    LocalDate fechaRegistro = actual.getFechaRegistro();
    Cliente cliente = clienteServicio.buscarEntidad(dto.getClienteId());
    mapper.map(dto, actual);
    actual.setIdCredito(id);
    actual.setCodigo(codigo);
    actual.setFechaRegistro(fechaRegistro);
    actual.setCliente(cliente);
    actual.setUsuarioId(usuarioId);
    return aDTO(repositorio.save(actual));
  }

  @Transactional
  public void eliminar(Long id, Long usuarioId) {
    Credito credito = buscarEntidad(id);
    if (!credito.getUsuarioId().equals(usuarioId))
      throw new ReglaNegocioException("No tienes permiso para eliminar este crédito");
    repositorio.delete(credito);
  }

  @Transactional(readOnly = true)
  public Credito buscarEntidad(Long id) {
    return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Crédito no encontrado"));
  }

  private CreditoDTO aDTO(Credito credito) {
    CreditoDTO dto = mapper.map(credito, CreditoDTO.class);
    Cliente cliente = credito.getCliente();
    dto.setClienteId(cliente.getIdCliente());
    dto.setClienteNombre(cliente.getNombres() + " " + cliente.getApellidoPaterno() + " " + cliente.getApellidoMaterno());
    dto.setClienteDocumento(cliente.getNumeroDocumento());
    dto.setClienteCorreo(cliente.getCorreo());
    dto.setClienteTelefono(cliente.getTelefono());
    dto.setClienteDireccion(cliente.getDireccion());
    return dto;
  }
}
