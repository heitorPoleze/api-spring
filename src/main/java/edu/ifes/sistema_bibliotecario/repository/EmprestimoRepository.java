package edu.ifes.sistema_bibliotecario.repository;

import edu.ifes.sistema_bibliotecario.domain.Emprestimo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDate;
import java.util.Optional;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long>, JpaSpecificationExecutor<Emprestimo> {

    @Override
    @EntityGraph(attributePaths = {"livro", "leitor"})
    Optional<Emprestimo> findById(Long id);

    @Override
    @EntityGraph(attributePaths = {"livro", "leitor"})
    Page<Emprestimo> findAll(Specification<Emprestimo> spec, Pageable pageable);

    @EntityGraph(attributePaths = {"livro", "leitor"})
    Page<Emprestimo> findByDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(LocalDate dataReferencia, Pageable pageable);

    long countByLeitorIdAndDataDevolucaoIsNull(Long leitorId);

    boolean existsByLeitorIdAndDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(Long leitorId, LocalDate dataReferencia);
}
