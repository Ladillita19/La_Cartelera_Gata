package org.example.la_cartelera_gata.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_respuesta;

    @Column(nullable = false)
    private String contenido;

    @CreationTimestamp
    @Column(nullable = false, name="fecha_respuesta")
    private LocalDateTime fecha_respuesta;

    // RELACION CON EL USUARIO Y EL TEMA

    @ManyToOne
    @JoinColumn (name="id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn (name="id_post")
    private Post post;


    public Respuesta() {}

    public long getId_respuesta() {
        return id_respuesta;
    }

    public void setId_respuesta(long id_respuesta) {
        this.id_respuesta = id_respuesta;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public LocalDateTime getFecha_respuesta() {
        return fecha_respuesta;
    }

    public void setFecha_respuesta(LocalDateTime fecha_respuesta) {
        this.fecha_respuesta = fecha_respuesta;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }
}
