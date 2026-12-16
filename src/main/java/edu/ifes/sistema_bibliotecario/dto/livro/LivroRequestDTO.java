package edu.ifes.sistema_bibliotecario.dto.livro;

import jakarta.validation.constraints.*;

import java.util.Set;

import static edu.ifes.sistema_bibliotecario.dto.ValidationConstants.ANO_PUBLICACAO_MIN;
import static edu.ifes.sistema_bibliotecario.dto.ValidationConstants.ISBN_LENGTH;
import static edu.ifes.sistema_bibliotecario.dto.ValidationConstants.TITULO_MAX;

public record LivroRequestDTO(
        @NotBlank(message = "O título é obrigatório")
        @Size(max = TITULO_MAX, message = "O título deve ter no máximo " + TITULO_MAX + " caracteres")
        String titulo,

        @NotBlank(message = "O ISBN é obrigatório")
        @Pattern(regexp = "\\d{" + ISBN_LENGTH + "}", message = "O ISBN deve conter exatamente " + ISBN_LENGTH + " dígitos")
        String isbn,

        @NotNull(message = "O ano de publicação é obrigatório")
        @Min(value = ANO_PUBLICACAO_MIN, message = "O ano de publicação deve ser a partir de " + ANO_PUBLICACAO_MIN)
        Integer anoPublicacao,

        @NotNull(message = "A quantidade total é obrigatória")
        @Positive(message = "A quantidade total deve ser maior que zero")
        Integer quantidadeTotal,

        @NotNull(message = "A categoria é obrigatória")
        Long categoriaId,

        @NotEmpty(message = "O livro deve ter pelo menos um autor")
        Set<@NotNull(message = "O id do autor não pode ser nulo") Long> autoresIds
) {
}
