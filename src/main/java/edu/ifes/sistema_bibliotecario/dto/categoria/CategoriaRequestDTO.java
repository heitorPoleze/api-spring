package edu.ifes.sistema_bibliotecario.dto.categoria;

import edu.ifes.sistema_bibliotecario.dto.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequestDTO(
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = ValidationConstants.NOME_CATEGORIA_MAX, message = "O nome deve ter no máximo " +
                ValidationConstants.NOME_CATEGORIA_MAX + " caracteres")
        String nome,

        @Size(max = ValidationConstants.DESCRICAO_MAX, message = "A descrição deve ter no máximo " +
                ValidationConstants.DESCRICAO_MAX + " caracteres")
        String descricao
) {
}
