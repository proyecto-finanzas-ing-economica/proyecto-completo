package com.upc.creditovehicular.repositorios;

import com.upc.creditovehicular.entidades.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
    List<Cliente> findByUsuarioId(Long usuarioId);
    boolean existsByNumeroDocumentoAndUsuarioId(String numeroDocumento, Long usuarioId);
    boolean existsByCorreoIgnoreCaseAndUsuarioId(String correo, Long usuarioId);
}
