package com.stivanzin.sistemaBibiloteca.dto.DTOemprestimo;

import com.stivanzin.sistemaBibiloteca.models.Livro;
import com.stivanzin.sistemaBibiloteca.models.Usuario;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class EmprestimoPostDTO {

    private Long idUsuario;
    private Long idLivros;
}
