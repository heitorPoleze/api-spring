package edu.ifes.sistema_bibliotecario.domain.especificacao;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import edu.ifes.sistema_bibliotecario.domain.Leitor;
import edu.ifes.sistema_bibliotecario.domain.TipoPessoa;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public final class LeitorEspecificacoes {

    private LeitorEspecificacoes() {
    }

    public static Specification<Leitor> doTipo(TipoPessoa tipo) {
        if (Objects.isNull(tipo)) return Specification.unrestricted();

        return (root, query, cb) -> cb.equal(root.get("tipoPessoa"), tipo);
    }

    public static Specification<Leitor> nomeContem(String nome){
        if (Objects.isNull(nome) || nome.isBlank()) return Specification.unrestricted();

        String padrao = "%" + nome.trim().toLowerCase() + "%";

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("nome")), padrao
        );
    }
}
