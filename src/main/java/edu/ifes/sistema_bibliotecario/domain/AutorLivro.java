package edu.ifes.sistema_bibliotecario.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "autores_livros",
        uniqueConstraints = @UniqueConstraint(columnNames = {"autor_id_FK", "livro_id_FK"})
)
public class AutorLivro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "autor_id_FK", nullable = false)
    private Autor autor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "livro_id_FK", nullable = false)
    private Livro livro;
}
