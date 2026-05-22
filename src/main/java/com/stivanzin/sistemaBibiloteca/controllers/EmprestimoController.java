package com.stivanzin.sistemaBibiloteca.controllers;

import com.stivanzin.sistemaBibiloteca.dto.DTOemprestimo.EmprestimoPostDTO;
import com.stivanzin.sistemaBibiloteca.models.Emprestimo;
import com.stivanzin.sistemaBibiloteca.services.EmprestimoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emprestimo")
@RequiredArgsConstructor
public class EmprestimoController {

    public final EmprestimoService emprestimoService;

    @GetMapping
    public final Page<Emprestimo> listAll(Pageable pageable) {
        return emprestimoService.listAll(pageable);
    }

    @PostMapping
    public ResponseEntity<Emprestimo> create(@RequestBody EmprestimoPostDTO emprestimoPostDTO) {
        return new ResponseEntity<>(emprestimoService.create(emprestimoPostDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Emprestimo findById(@PathVariable Long id) {
        return emprestimoService.findByIdOrThrowNotFoundException(id);
    }

    @PutMapping("/{id}")
    public Emprestimo devolver(@PathVariable Long id) {
        return emprestimoService.devolver(id);
    }
}
