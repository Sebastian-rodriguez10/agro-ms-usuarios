package com.agronet.agro_ms_usuarios.auth.dto;

import com.agronet.agro_ms_usuarios.auth.enums.Rol;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String accessToken;
    private String tokenType;
    private Long id;
    private String nombre;
    private String correo;
    private Rol rol;
}