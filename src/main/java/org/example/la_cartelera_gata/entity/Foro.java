package org.example.la_cartelera_gata.entity;

import jakarta.persistence.*;
import org.example.la_cartelera_gata.entity.enums.EstadoForo;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Foro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_foro;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column (nullable = false)
    private String contenido;

    @CreationTimestamp
    @Column(nullable=false, name="fecha_creacion")
    private LocalDateTime fecha_creacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoForo estado;

    // Relacion con el Usuario

    @ManyToOne
    @JoinColumn(name="id_usuario")
    private Usuario usuario;

    public Foro() {}

    public long getId_foro() {
        return id_foro;
    }

    public void setId_foro(long id_foro) {
        this.id_foro = id_foro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public LocalDateTime getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(LocalDateTime fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public EstadoForo getEstado() {
        return estado;
    }

    public void setEstado(EstadoForo estado) {
        this.estado = estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
