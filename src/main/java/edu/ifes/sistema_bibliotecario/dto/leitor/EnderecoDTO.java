package edu.ifes.sistema_bibliotecario.dto.leitor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import static edu.ifes.sistema_bibliotecario.dto.ValidationConstants.CEP_LENGTH;
import static edu.ifes.sistema_bibliotecario.dto.ValidationConstants.CIDADE_MAX;
import static edu.ifes.sistema_bibliotecario.dto.ValidationConstants.LOGRADOURO_MAX;
import static edu.ifes.sistema_bibliotecario.dto.ValidationConstants.UF_LENGTH;

public record EnderecoDTO(
        @Size(max = LOGRADOURO_MAX, message = "O logradouro deve ter no máximo " + LOGRADOURO_MAX + " caracteres")
        String logradouro,

        @Size(max = CIDADE_MAX, message = "A cidade deve ter no máximo " + CIDADE_MAX + " caracteres")
        String cidade,

        @NotBlank(message = "A UF é obrigatória")
        @Pattern(regexp = "[A-Z]{" + UF_LENGTH + "}", message = "A UF deve conter " + UF_LENGTH + " letras maiúsculas")
        String uf,

        @NotBlank(message = "O CEP é obrigatório")
        @Pattern(regexp = "\\d{" + CEP_LENGTH + "}", message = "O CEP deve conter exatamente " + CEP_LENGTH + " dígitos")
        String cep
) {
}
