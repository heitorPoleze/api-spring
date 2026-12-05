package edu.ifes.sistema_bibliotecario.dto.autor;

import edu.ifes.sistema_bibliotecario.dto.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AutorRequestDTO(
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = ValidationConstants.NOME_MAX, message = "O nome deve ter no máximo " +
                ValidationConstants.NOME_MAX + " caracteres")
        String nome,

        @Size(max = ValidationConstants.NACIONALIDADE_MAX, message = "A nacionalidade deve ter no máximo " +
                ValidationConstants.NACIONALIDADE_MAX + " caracteres")
        String nacionalidade
) {
}
