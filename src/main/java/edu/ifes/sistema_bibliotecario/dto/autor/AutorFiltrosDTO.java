package edu.ifes.sistema_bibliotecario.dto.autor;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import org.springframework.data.jpa.domain.Specification;

import static edu.ifes.sistema_bibliotecario.domain.especificacao.AutorEspecificacoes.nomeContem;

public record AutorFiltrosDTO(
        String nome
) {
    public Specification<Autor> toSpecification() {
        return Specification.allOf(
                nomeContem(nome)
        );
    }
}
