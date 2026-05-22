package com.stivanzin.sistemaBibiloteca.mapper;

import com.stivanzin.sistemaBibiloteca.models.Emprestimo;
import com.stivanzin.sistemaBibiloteca.models.Livro;
import com.stivanzin.sistemaBibiloteca.models.Usuario;
import org.springframework.stereotype.Component;

@Component
public class EmprestimoMapper {

    public Emprestimo toEntity(Usuario usuario, Livro livro) {
        return Emprestimo.builder()
                .usuario(usuario).livro(livro).build();
    }

}
