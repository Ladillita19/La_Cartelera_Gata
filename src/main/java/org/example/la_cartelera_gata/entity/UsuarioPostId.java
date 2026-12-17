package org.example.la_cartelera_gata.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class UsuarioPostId implements Serializable {
    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "id_post")
    private Long idPost;

    public UsuarioPostId() {}

    public UsuarioPostId(Long idUsuario, Long idPost) {
        this.idUsuario = idUsuario;
        this.idPost = idPost;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdPost() {
        return idPost;
    }

    public void setIdPost(Long idPost) {
        this.idPost = idPost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UsuarioPostId that)) return false;
        return Objects.equals(idUsuario, that.idUsuario)
                && Objects.equals(idPost, that.idPost);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, idPost);
    }
}
