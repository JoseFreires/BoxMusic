package com.zedev.boxmusic.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_musica")
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String titulo;
    private int duracaoSegundos;

    @ManyToOne
    @JoinColumn(name = "album_id")
    private Album album;

    @ManyToOne
    @JoinColumn(name = "artista_principal_id")
    private Artista artistaPrincipal;

    public void setArtistaPrincipal(Artista artistaPrincipal) {
        this.artistaPrincipal = artistaPrincipal;
    }

    public Musica(){}

    public Musica(String titulo, int duracaoSegundos, Artista artistaPrincipal) {
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
        this.artistaPrincipal = artistaPrincipal;
    }


    public void setAlbum(Album album) {
        this.album = album;
    }

    public String getTitulo() {
        return titulo;
    }

    public Album getAlbum() {
        return album;
    }

    public Artista getArtistaPrincipal() {
        return artistaPrincipal;
    }

    @Override
    public String toString() {
        return titulo + artistaPrincipal + " [" + duracaoSegundos + "s]";
    }
}
