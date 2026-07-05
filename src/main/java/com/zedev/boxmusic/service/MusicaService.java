package com.zedev.boxmusic.service;

import com.zedev.boxmusic.model.Musica;
import com.zedev.boxmusic.repository.MusicaRepository;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class MusicaService {
    private final MusicaRepository musicaRepository;
    private final ArtistaService artistaService;
    private final Scanner sc;

    public MusicaService(MusicaRepository musicaRepository, ArtistaService artistaService, Scanner sc) {
        this.musicaRepository = musicaRepository;
        this.artistaService = artistaService;
        this.sc = sc;
    }

    public void cadastrarMusica() {
        System.out.println("De qual artista deseja adicionar a música?");
        var artistaEscolhido = artistaService.selecionarArtista();
        if (artistaEscolhido.isEmpty()) return;

        System.out.println("--- Preencha as informações da música ---");
        System.out.print("Nome: ");
        var nome = sc.nextLine();
        System.out.print("Duração (segundos): ");
        var duracao = Integer.parseInt(sc.nextLine());

        Musica musica = new Musica(nome, duracao, artistaEscolhido.get());
        musicaRepository.save(musica);
        System.out.println("Música " + nome + " criada com sucesso");
    }

    public void listarMusicasPorArtista() {
        System.out.println("De qual artista deseja visualizar as músicas?");
        var artistaEscolhido = artistaService.selecionarArtista();
        if (artistaEscolhido.isEmpty()) return;

        var musicasArtista = musicaRepository.buscarPorArtista(artistaEscolhido.get());
        System.out.println("Músicas do artista " + artistaEscolhido.get().getNome());
        musicasArtista.forEach(m -> {
            String info = m.getAlbum() != null
                    ? "-> " + m.getTitulo() + " | " + m.getAlbum()
                    : "-> " + m.getTitulo();
            System.out.println(info);
        });
    }
}
