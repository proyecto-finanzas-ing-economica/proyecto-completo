package com.upc.creditovehicular.repositorios;
import com.upc.creditovehicular.entidades.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PagoRepositorio extends JpaRepository<Pago, Long> {
  List<Pago> findByCreditoIdCreditoOrderByNumeroCuotaAsc(Long creditoId);
  List<Pago> findByCreditoUsuarioId(Long usuarioId);
  boolean existsByCreditoIdCreditoAndNumeroCuota(Long creditoId, Integer numeroCuota);
}
