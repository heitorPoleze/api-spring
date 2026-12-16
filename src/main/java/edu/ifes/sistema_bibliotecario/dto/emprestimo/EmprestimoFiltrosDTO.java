package edu.ifes.sistema_bibliotecario.dto.emprestimo;

import edu.ifes.sistema_bibliotecario.domain.Emprestimo;
import edu.ifes.sistema_bibliotecario.domain.STATUS;
import edu.ifes.sistema_bibliotecario.domain.especificacao.EmprestimoEspecificacoes;
import org.springframework.data.jpa.domain.Specification;

import static edu.ifes.sistema_bibliotecario.domain.especificacao.EmprestimoEspecificacoes.doLeitor;

public record EmprestimoFiltrosDTO(
        Long leitorId,
        STATUS status
) {
    public Specification<Emprestimo> toSpecification() {
        return Specification.allOf(
                doLeitor(leitorId),
                EmprestimoEspecificacoes.status(status)
        );
    }
}
