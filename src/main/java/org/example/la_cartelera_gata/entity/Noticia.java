package org.example.la_cartelera_gata.entity;

import jakarta.persistence.*;
import org.example.la_cartelera_gata.entity.enums.EstadoNoticia;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Noticia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_noticia;
    @Column(nullable = false, length = 200)
    private String titulo;
    @Column (nullable = false)
    private String contenido;
    @Column (nullable = true)
    private String imagen;

    @CreationTimestamp
    @Column(nullable = false, updatable = false, name="fecha_publicacion")
    private LocalDateTime fecha_publicacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoNoticia estado;

    // RELACION CON EL USUARIO

        @ManyToOne
        @JoinColumn(name="id_usuario")
        private Usuario usuario;


        public Noticia() {}

    public long getId_noticia() {
        return id_noticia;
    }

    public void setId_noticia(long id_noticia) {
        this.id_noticia = id_noticia;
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

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public LocalDateTime getFecha_publicacion() {
        return fecha_publicacion;
    }

    public void setFecha_publicacion(LocalDateTime fecha_publicacion) {
        this.fecha_publicacion = fecha_publicacion;
    }

    public EstadoNoticia getEstado() {
        return estado;
    }

    public void setEstado(EstadoNoticia estado) {
        this.estado = estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
