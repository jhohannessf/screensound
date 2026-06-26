package br.com.alura.screensound.service;

import br.com.alura.screensound.model.Artista;
import br.com.alura.screensound.model.Musica;
import br.com.alura.screensound.repository.MusicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MusicaService {

    private final MusicaRepository musicaRepository;

    public MusicaService(MusicaRepository musicaRepository) {
        this.musicaRepository = musicaRepository;
    }

    public Musica cadastrarMusica(String titulo, Artista artista) {
        if (musicaRepository.existsByTitulo(titulo)) {
            throw new IllegalArgumentException("Música já cadastrada: " + titulo);
        }
        return musicaRepository.save(new Musica(titulo, artista));
    }

    public void buscarMusicasPorArtista(String nome) {
        List<Musica> musicas = musicaRepository.findByArtistaNomeContainingIgnoreCase(nome);
        musicas.forEach(m -> {
            System.out.println("\nMúsicas: " + m.getTitulo());
            System.out.println(" - Artista: " + m.getArtista().getNome());
            });
    }
}
