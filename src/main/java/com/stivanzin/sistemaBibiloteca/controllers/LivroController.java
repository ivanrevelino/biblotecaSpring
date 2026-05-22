package com.stivanzin.sistemaBibiloteca.controllers;

import com.stivanzin.sistemaBibiloteca.dto.DTOlivro.LivroPostDTO;
import com.stivanzin.sistemaBibiloteca.dto.DTOlivro.LivroPutDTO;
import com.stivanzin.sistemaBibiloteca.models.Livro;
import com.stivanzin.sistemaBibiloteca.services.LivroService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livro")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService livroService;

    @GetMapping
    public Page<Livro> listAll(Pageable pageable) {
        return livroService.listAll(pageable);
    }

    @PostMapping
    public Livro save(@RequestBody LivroPostDTO livroPostDTO) {
        return livroService.add(livroPostDTO);
    }

    @PostMapping("/{id}")
    public Livro findById(@PathVariable Long id) {
        return livroService.findByIdOrThrowNotFoundException(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable  Long id) {
        livroService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public Livro update(@PathVariable Long id, LivroPutDTO livroPutDTO) {
        return livroService.update(id, livroPutDTO);
    }
}
