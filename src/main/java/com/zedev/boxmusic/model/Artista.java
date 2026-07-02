package com.zedev.boxmusic.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tbl_artista")
public class Artista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(unique = true)
    private String nome;

    private String nacionalidade;
    private int anoNascimento;

    @Enumerated(EnumType.STRING)
    private Genero genero;

    @OneToMany(mappedBy = "artistaPrincipal",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER)
    private List<Album> albuns;

    public Artista(){}

    public Artista(String nome, String nacionalidade, int anoNascimento, Genero genero) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.anoNascimento = anoNascimento;
        this.genero = genero;
        this.albuns = new ArrayList<>();
    }

    public void adicionarAlbum(Album album) {
        albuns.add(album);
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public List<Album> getAlbuns() {
        return albuns;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | " +
                "Nacionalidade: " + nacionalidade + " | " +
                "Ano de Nascimento: " + anoNascimento + " | " +
                "Genero: " + genero;
    }
}
