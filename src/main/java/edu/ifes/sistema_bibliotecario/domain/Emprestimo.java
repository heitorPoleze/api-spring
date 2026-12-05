package edu.ifes.sistema_bibliotecario.domain;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "emprestimos")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Emprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "livro_id_FK", nullable = false)
    private Livro livro;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "leitor_id_FK", nullable = false)
    private Leitor leitor;

    @Column(name="data_emprestimo")
    private LocalDate dataEmprestimo;

    @Column(name="data_devolucao")
    private LocalDate dataDevolucao;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal multa;

    @Column(name="data_prevista_devolucao")
    private LocalDate dataPrevistaDevolucao;

    public STATUS statusEmprestimo() {
        return this.isAtivo() ? STATUS.ATIVO : STATUS.DEVOLVIDO;
    }

    public boolean isAtivo() {
        return this.dataDevolucao == null;
    }

    public boolean isAtrasado(LocalDate dataReferencia) {
        return this.isAtivo()
                && this.dataPrevistaDevolucao != null
                && dataReferencia.isAfter(this.dataPrevistaDevolucao);
    }
}
