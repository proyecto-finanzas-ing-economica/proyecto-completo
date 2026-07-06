package com.upc.creditovehicular.servicios;

import com.upc.creditovehicular.dtos.LoginRequestDTO;
import com.upc.creditovehicular.dtos.LoginResponseDTO;
import com.upc.creditovehicular.dtos.RegistroRequestDTO;
import com.upc.creditovehicular.dtos.UsuarioDTO;
import com.upc.creditovehicular.entidades.Usuario;
import com.upc.creditovehicular.exceptions.ReglaNegocioException;
import com.upc.creditovehicular.repositorios.UsuarioRepositorio;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UsuarioServicio {

    private final UsuarioRepositorio repositorio;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioServicio(UsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public UsuarioDTO registrar(RegistroRequestDTO dto) {
        if (repositorio.existsByEmailIgnoreCase(dto.getEmail()))
            throw new ReglaNegocioException("El correo ya está registrado");

        Usuario u = new Usuario();
        u.setNombre(dto.getNombre().trim());
        u.setEmail(dto.getEmail().trim().toLowerCase());
        u.setContrasena(encoder.encode(dto.getContrasena()));
        u.setEstado("Activo");
        u.setFechaRegistro(LocalDate.now());
        repositorio.save(u);

        return aDTO(u);
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {
        Usuario u = repositorio.findByEmailIgnoreCase(dto.getEmail())
            .orElseThrow(() -> new ReglaNegocioException("Credenciales incorrectas"));

        if (!"Activo".equals(u.getEstado()))
            throw new ReglaNegocioException("La cuenta está inactiva");

        if (!encoder.matches(dto.getContrasena(), u.getContrasena()))
            throw new ReglaNegocioException("Credenciales incorrectas");

        LoginResponseDTO response = new LoginResponseDTO();
        response.setIdUsuario(u.getIdUsuario());
        response.setNombre(u.getNombre());
        response.setEmail(u.getEmail());
        return response;
    }

    public List<UsuarioDTO> listar() {
        return repositorio.findAll().stream().map(this::aDTO).toList();
    }

    private UsuarioDTO aDTO(Usuario u) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(u.getIdUsuario());
        dto.setNombre(u.getNombre());
        dto.setEmail(u.getEmail());
        dto.setEstado(u.getEstado());
        dto.setFechaRegistro(u.getFechaRegistro());
        return dto;
    }
}
