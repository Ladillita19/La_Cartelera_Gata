package org.example.la_cartelera_gata.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "favoritos")
public class Favoritos {
    @EmbeddedId
    private UsuarioPostId id;

    @MapsId("idUsuario")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @MapsId("idPost")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_post", nullable = false)
    private Post post;

    public Favoritos() {}

    public UsuarioPostId getId() {
        return id;
    }

    public void setId(UsuarioPostId id) {
        this.id = id;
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
