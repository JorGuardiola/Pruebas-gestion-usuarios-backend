package com.ejemplo.practicas.gestion_usuarios.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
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
}
