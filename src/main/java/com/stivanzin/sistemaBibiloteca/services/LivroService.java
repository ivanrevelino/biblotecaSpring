package com.stivanzin.sistemaBibiloteca.services;

import com.stivanzin.sistemaBibiloteca.repository.LivroRepository;
import com.stivanzin.sistemaBibiloteca.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
}
