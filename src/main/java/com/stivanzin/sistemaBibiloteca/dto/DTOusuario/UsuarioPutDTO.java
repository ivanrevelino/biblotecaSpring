package com.stivanzin.sistemaBibiloteca.dto.DTOusuario;

import lombok.Data;

@Data
public class UsuarioPutDTO {

    private Long id;
    private String name;
    private String email;
}
