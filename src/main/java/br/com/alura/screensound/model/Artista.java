package br.com.alura.screensound.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data // Substitui os getters, setters e ToString
@NoArgsConstructor // Cria o Construtor padrão exigido pelo JPA

@Entity
@Table(name = "artistas")
public class Artista {
    @Setter(AccessLevel.NONE)  // ← bloqueia o setter só do id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoArtista tipo;
    @Enumerated(EnumType.STRING)
    private Genero genero;

    private LocalDate dataNascimento;

    private Boolean ativo;

    @Column(length = 1000)
    private String biografia;

    @ToString.Exclude
    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Musica> musicas = new ArrayList<>();

    // Construtor customizado
    public Artista(String nome, TipoArtista tipo, Genero genero) {
        this.nome = nome;
        this.tipo = tipo;
        this.genero = genero;
        this.ativo = true;
    }
    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        musica.setArtista(this);
    }
}
