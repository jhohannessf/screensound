package br.com.alura.screensound.repository;

import br.com.alura.screensound.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MusicaRepository extends JpaRepository<Musica, Long> {
    boolean existsByTitulo(String titulo);

    // Usando Query Method ou Derived Query
    List<Musica> findByArtistaNomeContainingIgnoreCase(String nome);

    // Usando JPQL
    @Query("SELECT m FROM Artista a JOIN a.musicas m WHERE a.nome ILIKE %:nome%")
    List<Musica> buscarMusicaPorArtista(@Param("nome") String nome);

}
