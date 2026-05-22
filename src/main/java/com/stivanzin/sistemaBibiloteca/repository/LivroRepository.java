package com.stivanzin.sistemaBibiloteca.repository;

import com.stivanzin.sistemaBibiloteca.models.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
