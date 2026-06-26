package br.com.alura.screensound.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
@Table(name = "musicas")
public class Musica {
    @Setter(AccessLevel.NONE)  // ← bloqueia o setter só do id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String titulo;

    private String album;

    private Integer duracaoEmSegundos;

    private LocalDate dataLancamento;

    private Long reproducoes;

    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "artista_id")
    private Artista artista;

    // Construtor customizado
    public Musica(String titulo, Artista artista) {
        this.titulo = titulo;
        this.artista = artista;
    }
}
