
package com.agronet.agro_ms_usuarios.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.agronet.agro_ms_usuarios.auth.dto.RegisterRequest;
import com.agronet.agro_ms_usuarios.auth.entity.Usuarios;
import com.agronet.agro_ms_usuarios.auth.enums.EstadoCuenta;
import com.agronet.agro_ms_usuarios.auth.enums.Rol;
import com.agronet.agro_ms_usuarios.auth.repository.UsuariosRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuariosRepository usuariosRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest request) {

        // 1. Comprobar si el correo ya está registrado
        if (usuariosRepository.existsByCorreo(request.getCorreo())) {
            throw new IllegalArgumentException(
                "El correo electrónico ya está registrado"
            );
        }

        // 2. Validar que el rol sea permitido
        if (request.getRol() == Rol.Administrador) {
            throw new IllegalArgumentException(
                "No está permitido registrarse como administrador"
            );
        }

        // 3. Crear el usuario
        Usuarios usuario = new Usuarios();

        // 4. Asignar los datos recibidos
        usuario.setNombre(request.getNombre());
        usuario.setCorreo(request.getCorreo());
        usuario.setTelefono(request.getTelefono());
        usuario.setRol(request.getRol());

        // 5. Cifrar la contraseña
        usuario.setContraseniaCifrada(
            passwordEncoder.encode(request.getContrasenia())
        );

        // 6. Establecer el estado inicial
        usuario.setEstadoCuenta(EstadoCuenta.Activo);

        // 7. Guardar en la base de datos
        usuariosRepository.save(usuario);
    }
}
