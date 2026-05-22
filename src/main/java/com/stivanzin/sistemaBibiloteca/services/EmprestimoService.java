package com.stivanzin.sistemaBibiloteca.services;

import com.stivanzin.sistemaBibiloteca.dto.DTOemprestimo.EmprestimoPostDTO;
import com.stivanzin.sistemaBibiloteca.mapper.EmprestimoMapper;
import com.stivanzin.sistemaBibiloteca.models.Emprestimo;
import com.stivanzin.sistemaBibiloteca.models.Livro;
import com.stivanzin.sistemaBibiloteca.models.Usuario;
import com.stivanzin.sistemaBibiloteca.repository.EmprestimoRepository;
import com.stivanzin.sistemaBibiloteca.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final EmprestimoMapper emprestimoMapper;

    private final UsuarioService usuarioService;
    private final LivroService livroService;

    public Page<Emprestimo> listAll(Pageable pageable) {
        return emprestimoRepository.findAll(pageable);
    }

    @Transactional
    public Emprestimo create(EmprestimoPostDTO emprestimoPostDTO) {
        Usuario usuario = usuarioService.findByIdOrThrowNotFoundException(emprestimoPostDTO.getIdUsuario());
        Livro livro = livroService.findByIdOrThrowNotFoundException(emprestimoPostDTO.getIdLivros());
        livroService.diminuirQuantidade(livro.getId());

        Emprestimo emprestimo = emprestimoMapper.toEntity(usuario, livro);
        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.setStatus(true);
        return emprestimoRepository.save(emprestimo);
    }

    public Emprestimo findByIdOrThrowNotFoundException(Long id) {
        return emprestimoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emprestimo nao existe"));
    }

    @Transactional
    public Emprestimo devolver(Long id) {
        Emprestimo emprestimo = findByIdOrThrowNotFoundException(id);

        if (!emprestimo.isStatus()) throw new RuntimeException("Emprestimo ja devolvido");

        livroService.aumentarQuantidade(emprestimo.getLivro().getId());
        emprestimo.setStatus(false);
        emprestimo.setDataDevolucao(LocalDate.now());
        return emprestimoRepository.save(emprestimo);
    }
}
