package com.stivanzin.sistemaBibiloteca.dto.DTOusuario;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UsuarioDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String email;
}
