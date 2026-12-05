package edu.ifes.sistema_bibliotecario.service;

import edu.ifes.sistema_bibliotecario.dto.relatorio.LivroRankingDTO;
import edu.ifes.sistema_bibliotecario.repository.RelatorioRankingLivroEmprestimoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RelatorioRankingLivroEmprestimoService {
    private final RelatorioRankingLivroEmprestimoRepository repository;

    @Transactional(readOnly = true)
    public Page<LivroRankingDTO> buscarRankingLivrosMaisEmprestados(Pageable pageable) {
        return this.repository.buscarRankingLivrosMaisEmprestados(pageable);
    }
}
