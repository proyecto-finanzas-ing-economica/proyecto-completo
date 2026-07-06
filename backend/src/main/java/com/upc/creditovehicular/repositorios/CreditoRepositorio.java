package com.upc.creditovehicular.repositorios;

import com.upc.creditovehicular.entidades.Credito;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CreditoRepositorio extends JpaRepository<Credito, Long> {
    List<Credito> findByClienteIdCliente(Long clienteId);
    List<Credito> findByUsuarioId(Long usuarioId);
    List<Credito> findByClienteIdClienteAndUsuarioId(Long clienteId, Long usuarioId);
    long countByEstadoIgnoreCase(String estado);
}
