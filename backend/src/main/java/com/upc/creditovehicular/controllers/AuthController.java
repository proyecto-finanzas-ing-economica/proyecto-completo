package com.upc.creditovehicular.controllers;

import com.upc.creditovehicular.dtos.LoginRequestDTO;
import com.upc.creditovehicular.dtos.LoginResponseDTO;
import com.upc.creditovehicular.dtos.RegistroRequestDTO;
import com.upc.creditovehicular.dtos.UsuarioDTO;
import com.upc.creditovehicular.servicios.UsuarioServicio;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioServicio servicio;

    public AuthController(UsuarioServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioDTO> registrar(@Valid @RequestBody RegistroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.registrar(dto));
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@Valid @RequestBody LoginRequestDTO dto) {
        return servicio.login(dto);
    }

    @GetMapping("/usuarios")
    public List<UsuarioDTO> listar() {
        return servicio.listar();
    }
}
