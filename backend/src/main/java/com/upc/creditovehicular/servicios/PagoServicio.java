package com.upc.creditovehicular.servicios;

import com.upc.creditovehicular.dtos.PagoDTO;
import com.upc.creditovehicular.entidades.Pago;
import com.upc.creditovehicular.exceptions.RecursoNoEncontradoException;
import com.upc.creditovehicular.repositorios.PagoRepositorio;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PagoServicio {
  private final PagoRepositorio repositorio;
  private final CreditoServicio creditoServicio;
  private final ModelMapper mapper;
  public PagoServicio(PagoRepositorio repositorio, CreditoServicio creditoServicio, ModelMapper mapper) { this.repositorio = repositorio; this.creditoServicio = creditoServicio; this.mapper = mapper; }

  @Transactional(readOnly = true)
  public List<PagoDTO> listar(Long usuarioId) {
    return repositorio.findByCreditoUsuarioId(usuarioId).stream().map(this::aDTO).toList();
  }
  @Transactional(readOnly = true)
  public List<PagoDTO> listarPorCredito(Long creditoId) { return repositorio.findByCreditoIdCreditoOrderByNumeroCuotaAsc(creditoId).stream().map(this::aDTO).toList(); }
  @Transactional(readOnly = true)
  public PagoDTO obtener(Long id) { return aDTO(buscarEntidad(id)); }

  @Transactional
  public PagoDTO registrar(PagoDTO dto) {
    Pago pago = mapper.map(dto, Pago.class);
    pago.setIdPago(null);
    pago.setCredito(creditoServicio.buscarEntidad(dto.getCreditoId()));
    return aDTO(repositorio.save(pago));
  }

  @Transactional
  public PagoDTO actualizar(Long id, PagoDTO dto) {
    Pago actual = buscarEntidad(id);
    mapper.map(dto, actual);
    actual.setIdPago(id);
    actual.setCredito(creditoServicio.buscarEntidad(dto.getCreditoId()));
    return aDTO(repositorio.save(actual));
  }

  @Transactional
  public void eliminar(Long id) { repositorio.delete(buscarEntidad(id)); }
  @Transactional(readOnly = true)
  private Pago buscarEntidad(Long id) { return repositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Pago no encontrado")); }
  private PagoDTO aDTO(Pago pago) { PagoDTO dto = mapper.map(pago, PagoDTO.class); dto.setCreditoId(pago.getCredito().getIdCredito()); return dto; }
}
