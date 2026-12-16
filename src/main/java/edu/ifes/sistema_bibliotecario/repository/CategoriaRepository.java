package edu.ifes.sistema_bibliotecario.repository;

import edu.ifes.sistema_bibliotecario.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    boolean existsByNomeIgnoreCase(String nome);

    @Query("SELECT COUNT(l) > 0 FROM Livro l WHERE l.categoria.id = :id")
    boolean possuiLivros(Long id);
}
