package com.zedev.boxmusic.repository;

import com.zedev.boxmusic.model.Album;
import com.zedev.boxmusic.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlbumRepository extends JpaRepository<Album, Long> {
    List<Album> findByArtistaPrincipal(Artista artista);
}
