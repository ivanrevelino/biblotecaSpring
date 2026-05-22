package com.stivanzin.sistemaBibiloteca.controllers;

import com.stivanzin.sistemaBibiloteca.dto.DTOusuario.UsuarioDTO;
import com.stivanzin.sistemaBibiloteca.dto.DTOusuario.UsuarioPutDTO;
import com.stivanzin.sistemaBibiloteca.mapper.UsuarioMapper;
import com.stivanzin.sistemaBibiloteca.models.Usuario;
import com.stivanzin.sistemaBibiloteca.repository.UsuarioRepository;
import com.stivanzin.sistemaBibiloteca.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;
    private final UsuarioRepository usuarioRepository;

    @GetMapping
    public Page<Usuario> listAll(Pageable pageable) {
        return usuarioService.listAll(pageable);
    }

    @PostMapping
    public Usuario add(@RequestBody @Valid  UsuarioDTO usuarioDTO) {
        return usuarioService.add(usuarioDTO);
    }

    @GetMapping("/{id}")
    public Usuario findById(@PathVariable @Valid Long id) {
        return usuarioService.findByIdOrThrowNotFoundException(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    public Usuario update(@RequestBody UsuarioPutDTO usuarioPutDTO) {
        return usuarioService.update(usuarioPutDTO);
    }
}
