package com.stivanzin.sistemaBibiloteca.mapper;

import com.stivanzin.sistemaBibiloteca.dto.DTOusuario.UsuarioDTO;
import com.stivanzin.sistemaBibiloteca.dto.DTOusuario.UsuarioPutDTO;
import com.stivanzin.sistemaBibiloteca.models.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO dto);

    void updateFromDto(UsuarioPutDTO dto, @MappingTarget Usuario usuario);
}
