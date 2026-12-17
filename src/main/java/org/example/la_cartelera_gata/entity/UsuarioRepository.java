package org.example.la_cartelera_gata.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    @Query("select case when count(u) > 0 then true else false end from Usuario u where u.email = :email")
    boolean existsByEmail(@Param("email") String email);
}
