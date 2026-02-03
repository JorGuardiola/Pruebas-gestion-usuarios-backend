package com.ejemplo.practicas.gestion_usuarios.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class SaludoService {
    public String generarMensaje() {
        return "Hola desde el Servicio inyectado!";
    }


    public Map<String, String> generarMensajeJson() {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Hola desde el Backend de PRUEBAS");
        respuesta.put("estado", "OK");
        return respuesta;
    }
}