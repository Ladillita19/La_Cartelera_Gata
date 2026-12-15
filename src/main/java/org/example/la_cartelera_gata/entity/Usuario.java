package org.example.la_cartelera_gata.entity;

import jakarta.persistence.*;

@Entity
public class Usuario {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = true)
    private String apellido;
    @Column(unique = true)
    private String email;

}
