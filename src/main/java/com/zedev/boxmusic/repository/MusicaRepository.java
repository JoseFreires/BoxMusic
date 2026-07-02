package com.zedev.boxmusic.repository;

import com.zedev.boxmusic.model.Artista;
import com.zedev.boxmusic.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
    @Query("SELECT m FROM Musica m WHERE m.artistaPrincipal = :artistaPrincipal")
    List<Musica> buscarPorArtista(@Param("artistaPrincipal") Artista artistaPrincipal);
}
