package com.stivanzin.sistemaBibiloteca.repository;

import com.stivanzin.sistemaBibiloteca.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
