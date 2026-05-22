package com.stivanzin.sistemaBibiloteca.dto.DTOlivro;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LivroPostDTO {
    @NotBlank
    private String name;

    @NotBlank
    private String author;

    @NotBlank
    private String isbn;

    @NotBlank
    private String category;

    @NotBlank
    private int amount;
}
