
package com.agronet.agro_ms_usuarios.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.agronet.agro_ms_usuarios.auth.dto.AuthResponse;
import com.agronet.agro_ms_usuarios.auth.dto.LoginRequest;
import com.agronet.agro_ms_usuarios.auth.dto.RegisterRequest;
import com.agronet.agro_ms_usuarios.auth.entity.Usuarios;
import com.agronet.agro_ms_usuarios.auth.enums.EstadoCuenta;
import com.agronet.agro_ms_usuarios.auth.enums.Rol;
import com.agronet.agro_ms_usuarios.auth.jwt.JwtService;
import com.agronet.agro_ms_usuarios.auth.repository.UsuariosRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuariosRepository usuariosRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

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


public AuthResponse login(LoginRequest request) {

    // 1. Buscar al usuario por su correo
    Usuarios usuario = usuariosRepository
            .findByCorreo(request.getCorreo())
            .orElseThrow(() -> new IllegalArgumentException(
                    "Correo o contraseña incorrectos"
            ));

    // 2. Comprobar si la cuenta está activa
    if (usuario.getEstadoCuenta() != EstadoCuenta.Activo) {
        throw new IllegalArgumentException(
                "La cuenta se encuentra bloqueada"
        );
    }

    // 3. Verificar la contraseña
    if (!passwordEncoder.matches(
            request.getContrasenia(),
            usuario.getContraseniaCifrada())) {

        throw new IllegalArgumentException(
                "Correo o contraseña incorrectos"
        );
    }

    // 4. Generar el JWT
    String token = jwtService.generateToken(usuario);

    // 5. Devolver la respuesta
    return new AuthResponse(
            token,
            "Bearer",
            usuario.getId(),
            usuario.getNombre(),
            usuario.getCorreo(),
            usuario.getRol()
    );
}

}
