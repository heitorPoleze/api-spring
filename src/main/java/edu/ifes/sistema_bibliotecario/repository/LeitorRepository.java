package edu.ifes.sistema_bibliotecario.repository;

import edu.ifes.sistema_bibliotecario.domain.Leitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface LeitorRepository extends JpaRepository<Leitor, Long>, JpaSpecificationExecutor<Leitor> {
    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    @Query("SELECT COUNT(e) > 0 FROM Emprestimo e WHERE e.leitor.id = :id AND e.dataDevolucao IS NULL")
    boolean possuiEmprestimoAtivo(Long id);

    @Modifying
    @Query("DELETE FROM Emprestimo e WHERE e.leitor.id = :id AND e.dataDevolucao IS NOT NULL")
    void deleteEmprestimosDevolvidos(Long id);
}
