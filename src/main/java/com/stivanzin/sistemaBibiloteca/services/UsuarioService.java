package com.stivanzin.sistemaBibiloteca.services;

import com.stivanzin.sistemaBibiloteca.dto.DTOusuario.UsuarioDTO;
import com.stivanzin.sistemaBibiloteca.dto.DTOusuario.UsuarioPutDTO;
import com.stivanzin.sistemaBibiloteca.mapper.UsuarioMapper;
import com.stivanzin.sistemaBibiloteca.models.Usuario;
import com.stivanzin.sistemaBibiloteca.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public Page<Usuario> listAll(Pageable pageable) {
        return usuarioRepository.findAll(pageable);
    }

    @Transactional
    public Usuario add(UsuarioDTO usuarioDTO) {
        Usuario entity = usuarioMapper.toEntity(usuarioDTO);
        return usuarioRepository.save(entity);
    }

    public Usuario findByIdOrThrowNotFoundException(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario nao foi encontrado"));
    }

    public void delete(Long id) {
        Usuario userToDelete = findByIdOrThrowNotFoundException(id);
        usuarioRepository.delete(userToDelete);
    }

    public Usuario update(UsuarioPutDTO usuarioPutDTO) {
        Usuario usuario = findByIdOrThrowNotFoundException(usuarioPutDTO.getId());
        usuarioMapper.updateFromDto(usuarioPutDTO, usuario);
        return usuarioRepository.save(usuario);
    }

}
