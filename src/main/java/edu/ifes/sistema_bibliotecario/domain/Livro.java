package edu.ifes.sistema_bibliotecario.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name = "livros")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, unique = false, length = 100)
    private String titulo;

    @Column(nullable = false, length = 13, columnDefinition = "CHAR(13)", unique = true)
    private String isbn;

    @Column(nullable = false)
    private Integer anoPublicacao;

    @Column(nullable = false)
    private Integer quantidadeTotal;

    @Column(nullable = false)
    private Integer quantidadeDisponivel;

    @Version
    private Long version;

    @CreationTimestamp
    @Column(name = "criado_em", updatable = false)
    private LocalDateTime criadoEm;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "categoria_id_FK", nullable = false)
    private Categoria categoria;

    @Builder.Default
    @ToString.Exclude
    @OneToMany(mappedBy = "livro", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AutorLivro> autores = new ArrayList<>();

    public boolean isDisponivel() {
        return this.quantidadeDisponivel != null && this.quantidadeDisponivel > 0;
    }
}