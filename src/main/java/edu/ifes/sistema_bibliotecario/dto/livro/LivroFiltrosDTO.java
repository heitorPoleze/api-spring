package edu.ifes.sistema_bibliotecario.dto.livro;

import edu.ifes.sistema_bibliotecario.domain.Livro;
import edu.ifes.sistema_bibliotecario.domain.especificacao.LivroEspecificacoes;
import org.springframework.data.jpa.domain.Specification;

import static edu.ifes.sistema_bibliotecario.domain.especificacao.LivroEspecificacoes.*;

public record LivroFiltrosDTO(
        String autor,
        Boolean disponivel,
        Long categoriaId,
        String titulo
) {
    public Specification<Livro> toEspecificacao() {
        return Specification.allOf(
                autorContem(autor),
                LivroEspecificacoes.disponivel(disponivel),
                LivroEspecificacoes.categoriaId(categoriaId),
                tituloContem(titulo)
        );
    }
}
