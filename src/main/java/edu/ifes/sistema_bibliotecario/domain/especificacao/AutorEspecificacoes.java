package edu.ifes.sistema_bibliotecario.domain.especificacao;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public final class AutorEspecificacoes {
    private AutorEspecificacoes() {}

    public static Specification<Autor> nomeContem(String nome){
        if (Objects.isNull(nome) || nome.isBlank()) return Specification.unrestricted();

        String padrao = "%" + nome.trim().toLowerCase() + "%";

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("nome")), padrao
        );
    }
}
