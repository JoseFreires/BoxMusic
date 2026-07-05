package com.zedev.boxmusic.service;

import com.zedev.boxmusic.model.Artista;
import com.zedev.boxmusic.model.Genero;
import com.zedev.boxmusic.repository.ArtistaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;

@Component
public class ArtistaService {
    private final ArtistaRepository artistaRepository;
    private final Scanner sc;

    public ArtistaService(ArtistaRepository artistaRepository, Scanner sc) {
        this.artistaRepository = artistaRepository;
        this.sc = sc;
    }

    public void cadastrarArtista() {
        System.out.println("--- Preencha as informações para cadastrar o artista ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Nacionalidade: ");
        String nacionalidade = sc.nextLine();

        System.out.print("Ano de nascimento: ");
        int anoNascimento = Integer.parseInt(sc.nextLine());

        Genero genero = null;
        while (genero == null) {
            System.out.print("Genero: ");
            try {
                genero = Genero.valueOf(sc.nextLine().trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Gênero inválido! Escolha uma das opções listadas.");
            }
        }

        Artista artista = new Artista(nome, nacionalidade, anoNascimento, genero);
        artistaRepository.save(artista);
        System.out.println("Artista " + nome + " criado com sucesso");
    }

    public void listarArtistas() {
        artistaRepository.findAll().forEach(a ->
                System.out.println(a.getNome() + " | " + a.getNacionalidade() + " | " + a.getGenero()));
    }

    public Optional<Artista> selecionarArtista() {
        listarArtistas();
        Optional<Artista> artista = artistaRepository.findByNomeContainingIgnoreCase(sc.nextLine());
        if (artista.isEmpty()) {
            System.out.println("Artista não encontrado.");
        }
        return artista;
    }
}
