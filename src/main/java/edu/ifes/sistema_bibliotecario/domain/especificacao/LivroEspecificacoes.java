package edu.ifes.sistema_bibliotecario.domain.especificacao;

import edu.ifes.sistema_bibliotecario.domain.Autor;
import edu.ifes.sistema_bibliotecario.domain.AutorLivro;
import edu.ifes.sistema_bibliotecario.domain.Livro;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public final class LivroEspecificacoes {

    private LivroEspecificacoes() {
    }

    public static Specification<Livro> autorContem(String nomeAutor) {
        if (Objects.isNull(nomeAutor) || nomeAutor.isBlank()) return Specification.unrestricted();

        return (root, query, cb) -> {
            query.distinct(true);
            return cb.like(
                    cb.lower(root.join("autores").get("autor").get("nome")),
                    "%" + nomeAutor.trim().toLowerCase() + "%"
            );
        };
    }

    public static Specification<Livro> disponivel(Boolean valor) {
        if (Objects.isNull(valor)) return Specification.unrestricted();

        return (root, query, cb) -> valor
                ? cb.greaterThan(root.get("quantidadeDisponivel"), 0)
                : cb.lessThanOrEqualTo(root.get("quantidadeDisponivel"), 0);
    }

    public static Specification<Livro> tituloContem(String titulo){
        if (Objects.isNull(titulo) || titulo.isBlank()) return Specification.unrestricted();

        String padrao = "%" + titulo.trim().toLowerCase() + "%";

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("titulo")), padrao
        );
    }

    public static Specification<Livro> categoriaId(Long categoriaId) {
        if (Objects.isNull(categoriaId)) return Specification.unrestricted();

        return ((root, query, cb) -> cb.equal(root.get("categoria").get("id"), categoriaId));
    }
}
