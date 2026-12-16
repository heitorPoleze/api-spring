package edu.ifes.sistema_bibliotecario.repository;

import edu.ifes.sistema_bibliotecario.domain.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Long>, JpaSpecificationExecutor<Livro> {

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Long id);

    @Override
    @EntityGraph(attributePaths = {"categoria", "autores", "autores.autor"})
    Optional<Livro> findById(Long id);

    @Override
    @EntityGraph(attributePaths = {"categoria"})
    Page<Livro> findAll(Specification<Livro> spec, Pageable pageable);

    @Query("SELECT COUNT(e) > 0 FROM Emprestimo e WHERE e.livro.id = :id AND e.dataDevolucao IS NULL")
    boolean possuiEmprestimoAtivo(Long id);

    @Modifying
    @Query("DELETE FROM Emprestimo e WHERE e.livro.id = :id AND e.dataDevolucao IS NOT NULL")
    void deleteEmprestimosDevolvidos(Long id);
}
