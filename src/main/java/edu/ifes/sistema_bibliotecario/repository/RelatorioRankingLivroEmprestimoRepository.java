package edu.ifes.sistema_bibliotecario.repository;

import edu.ifes.sistema_bibliotecario.domain.Emprestimo;
import edu.ifes.sistema_bibliotecario.dto.relatorio.LivroRankingDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RelatorioRankingLivroEmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    @Query("""
            SELECT new edu.ifes.sistema_bibliotecario.dto.relatorio.LivroRankingDTO(
                l.id,
                l.titulo,
                COUNT(e.id)
            )
            FROM Livro l
            LEFT JOIN Emprestimo e ON e.livro = l
            GROUP BY l.id, l.titulo
            ORDER BY COUNT(e.id) DESC, l.titulo ASC
            """)
    Page<LivroRankingDTO> buscarRankingLivrosMaisEmprestados(Pageable pageable);
}

