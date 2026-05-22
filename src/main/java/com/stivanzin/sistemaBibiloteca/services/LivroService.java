package com.stivanzin.sistemaBibiloteca.services;

import com.stivanzin.sistemaBibiloteca.dto.DTOlivro.LivroPostDTO;
import com.stivanzin.sistemaBibiloteca.dto.DTOlivro.LivroPutDTO;
import com.stivanzin.sistemaBibiloteca.mapper.LivroMapper;
import com.stivanzin.sistemaBibiloteca.models.Livro;
import com.stivanzin.sistemaBibiloteca.repository.LivroRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
    private final LivroMapper livroMapper;

    public Page<Livro> listAll(Pageable pageable) {
        return livroRepository.findAll(pageable);
    }

    public Livro add(LivroPostDTO livroPostDTO) {
        return livroRepository.save(livroMapper.toEntity(livroPostDTO));
    }

    public Livro findByIdOrThrowNotFoundException(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro nao encontrado"));
    }

    public void delete(Long id) {
        livroRepository.delete(findByIdOrThrowNotFoundException(id));
    }

    public Livro update(Long id, LivroPutDTO livroPutDTO) {
        Livro findById = findByIdOrThrowNotFoundException(id);
        livroMapper.updateFromDTO(livroPutDTO, findById);
        return livroRepository.save(findById);
    }

    @Transactional
    public void diminuirQuantidade(Long id) {
        Livro livroById = findByIdOrThrowNotFoundException(id);
        if (livroById.getAmount() <= 0) throw new RuntimeException("Livro Indisponivel");

        livroById.setAmount(livroById.getAmount() - 1);
    }

    @Transactional
    public void aumentarQuantidade(Long id) {
        Livro livroById = findByIdOrThrowNotFoundException(id);
        livroById.setAmount(livroById.getAmount() + 1);
    }
}
