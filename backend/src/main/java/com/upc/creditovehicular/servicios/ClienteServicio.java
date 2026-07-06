package com.upc.creditovehicular.servicios;

import com.upc.creditovehicular.dtos.ClienteDTO;
import com.upc.creditovehicular.entidades.Cliente;
import com.upc.creditovehicular.exceptions.RecursoNoEncontradoException;
import com.upc.creditovehicular.exceptions.ReglaNegocioException;
import com.upc.creditovehicular.repositorios.ClienteRepositorio;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class ClienteServicio {
  private final ClienteRepositorio repositorio;
  private final ModelMapper mapper;
  public ClienteServicio(ClienteRepositorio repositorio, ModelMapper mapper) { this.repositorio = repositorio; this.mapper = mapper; }

  @Transactional(readOnly = true)
  public List<ClienteDTO> listar(Long usuarioId) {
    return repositorio.findByUsuarioId(usuarioId).stream().map(this::aDTO).toList();
  }

  @Transactional(readOnly = true)
  public ClienteDTO obtener(Long id) { return aDTO(buscarEntidad(id)); }

  @Transactional
  public ClienteDTO registrar(ClienteDTO dto, Long usuarioId) {
    validarDuplicados(dto, null, usuarioId);
    Cliente cliente = mapper.map(dto, Cliente.class);
    cliente.setIdCliente(null);
    cliente.setUsuarioId(usuarioId);
    cliente.setCodigo(dto.getCodigo() == null || dto.getCodigo().isBlank()
        ? String.format("CL-%03d", repositorio.findByUsuarioId(usuarioId).size() + 1)
        : dto.getCodigo());
    cliente.setFechaRegistro(dto.getFechaRegistro() == null ? LocalDate.now() : dto.getFechaRegistro());
    return aDTO(repositorio.save(cliente));
  }

  @Transactional
  public ClienteDTO actualizar(Long id, ClienteDTO dto, Long usuarioId) {
    Cliente actual = buscarEntidad(id);
    if (!actual.getUsuarioId().equals(usuarioId))
      throw new ReglaNegocioException("No tienes permiso para modificar este cliente");
    validarDuplicados(dto, actual, usuarioId);
    String codigo = actual.getCodigo();
    LocalDate fechaRegistro = actual.getFechaRegistro();
    mapper.map(dto, actual);
    actual.setIdCliente(id);
    actual.setCodigo(codigo);
    actual.setFechaRegistro(fechaRegistro);
    actual.setUsuarioId(usuarioId);
    return aDTO(repositorio.save(actual));
  }

  @Transactional
  public void eliminar(Long id, Long usuarioId) {
    Cliente cliente = buscarEntidad(id);
    if (!cliente.getUsuarioId().equals(usuarioId))
      throw new ReglaNegocioException("No tienes permiso para eliminar este cliente");
    repositorio.delete(cliente);
  }

  @Transactional(readOnly = true)
  public Cliente buscarEntidad(Long id) {
    return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado"));
  }

  private void validarDuplicados(ClienteDTO dto, Cliente actual, Long usuarioId) {
    if ((actual == null || !actual.getNumeroDocumento().equals(dto.getNumeroDocumento()))
        && repositorio.existsByNumeroDocumentoAndUsuarioId(dto.getNumeroDocumento(), usuarioId))
      throw new ReglaNegocioException("El documento ya se encuentra registrado");
    if ((actual == null || !actual.getCorreo().equalsIgnoreCase(dto.getCorreo()))
        && repositorio.existsByCorreoIgnoreCaseAndUsuarioId(dto.getCorreo(), usuarioId))
      throw new ReglaNegocioException("El correo ya se encuentra registrado");
  }

  private ClienteDTO aDTO(Cliente cliente) {
    ClienteDTO dto = mapper.map(cliente, ClienteDTO.class);
    dto.setCreditosAsociados(cliente.getCreditos().size());
    return dto;
  }
}
