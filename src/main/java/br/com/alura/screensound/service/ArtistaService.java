package br.com.alura.screensound.service;

import br.com.alura.screensound.model.Artista;
import br.com.alura.screensound.model.Genero;
import br.com.alura.screensound.model.TipoArtista;
import br.com.alura.screensound.repository.ArtistaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistaService {

    // Declaração do Repository
    private final ArtistaRepository artistaRepository;

    // Inicializando o contrutor passando o Repository = injetando dependências
    public ArtistaService(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    public Artista cadastrarArtistas(String nome, TipoArtista tipoArtista, Genero genero) {
        if (artistaRepository.existsByNomeIgnoreCase(nome)) {
            throw new IllegalArgumentException("Artista já cadastrado: " + nome);
        }
        Artista artista = new Artista(nome, tipoArtista, genero);
        return artistaRepository.save(artista);
    }

    public Artista salvarArtista(Artista artista) {
        return artistaRepository.save(artista);
    }

    public List<Artista> buscarArtistaPorNome(String nome) {
        return artistaRepository.findByNomeContainingIgnoreCase(nome);
    }

    public void listarArtistasESuasMusicas() {
        List<Artista> artistas = artistaRepository.findAll();
        artistas.forEach(a -> {
            System.out.println("\nArtista: " + a.getNome());
            a.getMusicas().forEach(m -> {
                System.out.println(" - " + m.getTitulo());
            });
        });
    }
}
