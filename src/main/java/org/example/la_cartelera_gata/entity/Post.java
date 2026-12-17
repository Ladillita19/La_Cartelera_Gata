package org.example.la_cartelera_gata.entity;

import jakarta.persistence.*;
import org.example.la_cartelera_gata.entity.enums.Estado;
import org.example.la_cartelera_gata.entity.enums.EstadoPost;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_post;
    @Column(nullable = false, length = 200)
    private String titulo;
    @Column (nullable = false)
    private String contenido;
    @Column (nullable = true, length = 255)
    private String imagen;
    @CreationTimestamp
    @Column(nullable = false, name="fecha_publicacion", updatable = false)
    private LocalDateTime fecha_publicacion;
    @Enumerated(EnumType.STRING)
    @Column (nullable = false)
    private EstadoPost estado;


    // RELACION CON EL USUARIO Y EL LA CATEGORIA
    @ManyToOne
    @JoinColumn (name="id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn (name="id_categoria")
    private Categoria categoria;


    public Post() {}

    public long getId_post() {
        return id_post;
    }

    public void setId_post(long id_post) {
        this.id_post = id_post;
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

    public EstadoPost getEstado() {
        return estado;
    }

    public void setEstado(EstadoPost estado) {
        this.estado = estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
