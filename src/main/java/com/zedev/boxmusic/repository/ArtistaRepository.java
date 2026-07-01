package com.zedev.boxmusic.repository;

import com.zedev.boxmusic.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {
}
