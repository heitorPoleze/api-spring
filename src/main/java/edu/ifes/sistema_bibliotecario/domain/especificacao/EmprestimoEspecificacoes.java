package edu.ifes.sistema_bibliotecario.domain.especificacao;

import edu.ifes.sistema_bibliotecario.domain.Emprestimo;
import edu.ifes.sistema_bibliotecario.domain.STATUS;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public final class EmprestimoEspecificacoes {

    private EmprestimoEspecificacoes() {
    }

    public static Specification<Emprestimo> doLeitor(Long leitorId) {
        if (Objects.isNull(leitorId)) return Specification.unrestricted();

        return (root, query, cb) -> cb.equal(root.get("leitor").get("id"), leitorId);
    }

    public static Specification<Emprestimo> status(STATUS status) {
        if (Objects.isNull(status)) return Specification.unrestricted();

        return (root, query, cb) -> status == STATUS.ATIVO ?
                cb.isNull(root.get("dataDevolucao"))
                : cb.isNotNull(root.get("dataDevolucao"));
    }
}
