package edu.ifes.sistema_bibliotecario.dto.leitor;

import edu.ifes.sistema_bibliotecario.domain.Leitor;
import edu.ifes.sistema_bibliotecario.domain.TipoPessoa;
import edu.ifes.sistema_bibliotecario.domain.especificacao.LeitorEspecificacoes;
import org.springframework.data.jpa.domain.Specification;

import static edu.ifes.sistema_bibliotecario.domain.especificacao.LeitorEspecificacoes.doTipo;
import static edu.ifes.sistema_bibliotecario.domain.especificacao.LeitorEspecificacoes.nomeContem;

public record LeitorFiltrosDTO(
        TipoPessoa tipo,
        String nome
) {
    public Specification<Leitor> toEspecificacao() {
        return Specification.allOf(
                doTipo(tipo),
                nomeContem(nome)
        );
    }
}
