package com.agronet.agro_ms_usuarios.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuariosController {

    @GetMapping("/prueba")
    public String prueba() {
        return "Microservicio de usuarios funcionando correctamente";
    }
}
