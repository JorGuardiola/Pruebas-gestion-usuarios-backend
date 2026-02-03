package com.ejemplo.practicas.gestion_usuarios.controller;

import com.ejemplo.practicas.gestion_usuarios.model.Usuario;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.ejemplo.practicas.gestion_usuarios.service.SaludoService;

import java.util.Map;

@RestController // Le dice a Spring que esto es un punto de entrada API
@RequiredArgsConstructor // Lombok genera el constructor por ti para los campos 'final'
@CrossOrigin(origins = "http://localhost:4200") //permite que Angular te llame
public class HolaEjemploController {

    private final SaludoService saludoService;

    @GetMapping("/saludo") // La URL para acceder será http://localhost:8080/saludo
    public String saludar() {
        return saludoService.generarMensaje();
    }

    @GetMapping("/saludo-json")
    public Map<String, String> saludarJson() {
        return saludoService.generarMensajeJson();
    }

    @PostMapping("/crear-usuario")
    public Usuario recibirUsuario(@RequestBody @NonNull Usuario usuario) {
        // Simulamos que lo guardamos y lo devolvemos modificado
        usuario.setNombre(usuario.getNombre().toUpperCase() + " (PROCESADO EN JAVA)");
        return usuario;
    }
}
