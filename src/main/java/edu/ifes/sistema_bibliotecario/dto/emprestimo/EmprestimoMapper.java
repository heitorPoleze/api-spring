package edu.ifes.sistema_bibliotecario.dto.emprestimo;

import edu.ifes.sistema_bibliotecario.domain.Emprestimo;
import edu.ifes.sistema_bibliotecario.domain.Leitor;
import edu.ifes.sistema_bibliotecario.domain.Livro;
import edu.ifes.sistema_bibliotecario.dto.leitor.LeitorMapper;
import edu.ifes.sistema_bibliotecario.dto.livro.LivroMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class EmprestimoMapper {
    private final LivroMapper livroMapper;
    private final LeitorMapper leitorMapper;

    public Emprestimo novo(Livro livro, Leitor leitor, LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao) {
        return Emprestimo.builder()
                .livro(livro)
                .leitor(leitor)
                .dataEmprestimo(dataEmprestimo)
                .dataPrevistaDevolucao(dataPrevistaDevolucao)
                .multa(BigDecimal.ZERO)
                .build();
    }

    public EmprestimoResponseDTO toResponse(Emprestimo emprestimo) {
        return new EmprestimoResponseDTO(
                emprestimo.getId(),
                this.livroMapper.toResumo(emprestimo.getLivro()),
                this.leitorMapper.toResumo(emprestimo.getLeitor()),
                emprestimo.getDataEmprestimo(),
                emprestimo.getDataPrevistaDevolucao(),
                emprestimo.getDataDevolucao(),
                emprestimo.getMulta()
        );
    }
}
