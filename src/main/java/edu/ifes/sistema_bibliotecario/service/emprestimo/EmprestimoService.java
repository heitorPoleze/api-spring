package edu.ifes.sistema_bibliotecario.service.emprestimo;

import edu.ifes.sistema_bibliotecario.config.clock.ClockConfig;
import edu.ifes.sistema_bibliotecario.domain.Emprestimo;
import edu.ifes.sistema_bibliotecario.domain.Leitor;
import edu.ifes.sistema_bibliotecario.domain.Livro;
import edu.ifes.sistema_bibliotecario.dto.emprestimo.EmprestimoFiltrosDTO;
import edu.ifes.sistema_bibliotecario.dto.emprestimo.EmprestimoMapper;
import edu.ifes.sistema_bibliotecario.dto.emprestimo.EmprestimoRequestDTO;
import edu.ifes.sistema_bibliotecario.exception.NaoEncontradoException;
import edu.ifes.sistema_bibliotecario.exception.RegraDeNegocioVioladaException;
import edu.ifes.sistema_bibliotecario.repository.EmprestimoRepository;
import edu.ifes.sistema_bibliotecario.service.LeitorService;
import edu.ifes.sistema_bibliotecario.service.LivroService;
import edu.ifes.sistema_bibliotecario.service.emprestimo.strategy.RegraEmprestimoResolver;
import edu.ifes.sistema_bibliotecario.service.emprestimo.strategy.RegraEmprestimoStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EmprestimoService {
    private final EmprestimoRepository emprestimoRepository;
    private final EmprestimoMapper emprestimoMapper;
    private final LivroService livroService;
    private final LeitorService leitorService;
    private final RegraEmprestimoResolver regraEmprestimoResolver;
    private final ClockConfig clockConfig;

    /**
     * Concorrência (último exemplar): a baixa em quantidadeDisponivel é protegida pelo @Version de Livro.
     * Se duas transações leem o mesmo livro com 1 exemplar, a segunda a gravar encontra a versão alterada,
     * recebe OptimisticLockingFailureException (→ 409) e tem o empréstimo desfeito no rollback.
     */
    @Transactional
    public Emprestimo save(EmprestimoRequestDTO dto) {
        Leitor leitor = this.leitorService.findById(dto.leitorId());
        RegraEmprestimoStrategy regra = this.regraEmprestimoResolver.para(leitor.getTipoPessoa());
        LocalDate hoje = this.clockConfig.getDataAtual();

        if (this.emprestimoRepository.existsByLeitorIdAndDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(leitor.getId(), hoje)) {
            throw new RegraDeNegocioVioladaException("Leitor não pode ter mais um empréstimo, pois tem livros atrasados.");
        }
        if (this.emprestimoRepository.countByLeitorIdAndDataDevolucaoIsNull(leitor.getId()) >= regra.limiteAtivos()) {
            throw new RegraDeNegocioVioladaException("Leitor já atingiu o limite de empréstimos ativos (" + regra.limiteAtivos() + ").");
        }

        Livro livro = this.livroService.findById(dto.livroId());
        if (!livro.isDisponivel()) {
            throw new RegraDeNegocioVioladaException("Livro sem exemplares disponíveis.");
        }

        this.livroService.diminuirQtdDisponivel(livro);

        return this.emprestimoRepository.save(
                this.emprestimoMapper.novo(livro, leitor, hoje, regra.calcularDataPrevistaDevolucao(hoje)));
    }

    @Transactional(readOnly = true)
    public Page<Emprestimo> findByFiltros(EmprestimoFiltrosDTO filtros, Pageable pageable) {
        return this.emprestimoRepository.findAll(filtros.toSpecification(), pageable);
    }

    @Transactional(readOnly = true)
    public Emprestimo findById(long id) {
        return this.emprestimoRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Empréstimo não encontrado."));
    }

    @Transactional(readOnly = true)
    public Page<Emprestimo> findAtrasados(Pageable pageable) {
        return this.emprestimoRepository.findByDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(
                this.clockConfig.getDataAtual(), pageable);
    }

    @Transactional
    public Emprestimo devolver(long id) {
        Emprestimo emprestimo = this.findById(id);
        if (!emprestimo.isAtivo()) {
            throw new RegraDeNegocioVioladaException("Empréstimo já foi devolvido.");
        }

        LocalDate hoje = this.clockConfig.getDataAtual();
        if (emprestimo.isAtrasado(hoje)) {
            emprestimo.setMulta(this.regraEmprestimoResolver
                    .para(emprestimo.getLeitor().getTipoPessoa())
                    .calcularMulta(emprestimo.getDataPrevistaDevolucao(), hoje));
        }
        emprestimo.setDataDevolucao(hoje);

        this.livroService.aumentarQtdDisponivel(emprestimo.getLivro());
        return emprestimo;
    }
}
