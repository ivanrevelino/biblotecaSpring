package com.stivanzin.sistemaBibiloteca.services;

import com.stivanzin.sistemaBibiloteca.repository.EmprestimoRepository;
import com.stivanzin.sistemaBibiloteca.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
}
