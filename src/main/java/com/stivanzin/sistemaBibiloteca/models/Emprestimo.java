package com.stivanzin.sistemaBibiloteca.models;

import java.time.LocalDate;

public class Emprestimo {

    private Long id;
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private boolean status;
}
