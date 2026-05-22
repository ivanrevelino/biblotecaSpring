package com.stivanzin.sistemaBibiloteca.mapper;

import com.stivanzin.sistemaBibiloteca.dto.DTOlivro.LivroPostDTO;
import com.stivanzin.sistemaBibiloteca.dto.DTOlivro.LivroPutDTO;
import com.stivanzin.sistemaBibiloteca.models.Livro;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface LivroMapper {

    Livro toEntity(LivroPostDTO livroPostDTO);

    void updateFromDTO(LivroPutDTO livroPutDTO, @MappingTarget Livro livro);
}
