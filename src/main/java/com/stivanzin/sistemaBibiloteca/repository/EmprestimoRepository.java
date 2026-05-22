package com.stivanzin.sistemaBibiloteca.repository;

import com.stivanzin.sistemaBibiloteca.models.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}
