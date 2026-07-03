package com.zedev.boxmusic.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tbl_album")
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String titulo;
    private int anoLancamento;

    @ManyToOne
    @JoinColumn(name = "artista_principal_id")
    private Artista artistaPrincipal;

    @OneToMany(mappedBy = "album", fetch = FetchType.EAGER)
    private List<Musica> musicas;

    public void setArtistaPrincipal(Artista artistaPrincipal) {
        this.artistaPrincipal = artistaPrincipal;
    }

    public Album(){}

    public Album(String titulo, int anoLancamento, Artista artistaPrincipal) {
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
        this.artistaPrincipal = artistaPrincipal;
        this.musicas = new ArrayList<>();

        artistaPrincipal.adicionarAlbum(this);
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        musica.setAlbum(this);
    }

    public String getTitulo() {
        return titulo;
    }

    public Artista getArtistaPrincipal() {
        return artistaPrincipal;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    @Override
    public String toString() {
        return titulo + " (" + anoLancamento + ") - " + artistaPrincipal;
    }
}