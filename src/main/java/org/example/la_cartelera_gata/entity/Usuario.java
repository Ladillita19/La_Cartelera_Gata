package org.example.la_cartelera_gata.entity;

import jakarta.persistence.*;
import org.example.la_cartelera_gata.entity.enums.Estado;
import org.example.la_cartelera_gata.entity.enums.Rol;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Usuario {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id_usuario;
    @Column(nullable = false, length = 50)
    private String nombre;
    @Column(nullable = true, length = 50)
    private String apellidos;
    @Column(unique = true, length = 50)
    private String email;
    @Column(nullable = false)
    String password;
    @CreationTimestamp
    @Column(nullable = false, name="fecha_registro", updatable = false)
    private LocalDateTime fecha_registro;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estado estado;


    public Usuario() {}


    public long getId() {
        return id_usuario;
    }

    public void setId(long id) {
        this.id_usuario = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellidos;
    }

    public void setApellido(String apellidos) {
        this.apellidos = this.apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
