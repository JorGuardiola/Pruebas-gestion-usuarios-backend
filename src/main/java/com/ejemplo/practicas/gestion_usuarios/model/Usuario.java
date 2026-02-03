package com.ejemplo.practicas.gestion_usuarios.model;

import lombok.Data;

@Data // Lombok genera Getters, Setters y toString automáticamente
public class Usuario {
    private String nombre;
    private String email;
}
