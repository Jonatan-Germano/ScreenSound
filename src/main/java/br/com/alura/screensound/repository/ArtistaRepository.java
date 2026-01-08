package br.com.alura.screensound.repository;

import br.com.alura.screensound.model.Artista;
import br.com.alura.screensound.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {
    Optional<Artista> findByNomeContainingIgnoreCase(String nomeArtista);

//    @Query("SELECT a FROM Artista a WHERE a.nome ILIKE %:nome%")
//    List<Musica> buscarMusicasPorArtista(@Param("nome") String nome);

//    @Query("SELECT m FROM Musica m JOIN m.artista a WHERE a.nome ILIKE %:nome%")
//    List<Musica> buscarMusicasPorArtista(@Param("nome") String nome);

    @Query("SELECT m FROM Musica m WHERE m.nome ILIKE %:nome%")
    List<Musica> buscarMusicasPorArtista(@Param("nome") String nome);
}
