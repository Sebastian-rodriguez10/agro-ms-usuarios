package com.agronet.agro_ms_usuarios.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "direcciones")
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotBlank
    @Size(max = 80)
    @Column(name = "ciudad", length = 80, nullable = false)
    private String ciudad;

    @NotBlank
    @Size(max = 80)
    @Column(name = "departamento", length = 80, nullable = false)
    private String departamento;

    @NotBlank
    @Size(max = 150)
    @Column(name = "detalles", length = 150, nullable = false)
    private String detalles;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", referencedColumnName = "id")
    private Usuarios usuario;
}
