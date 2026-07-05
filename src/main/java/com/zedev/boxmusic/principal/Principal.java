package com.zedev.boxmusic.principal;

import com.zedev.boxmusic.model.Album;
import com.zedev.boxmusic.model.Artista;
import com.zedev.boxmusic.model.Genero;
import com.zedev.boxmusic.model.Musica;
import com.zedev.boxmusic.repository.AlbumRepository;
import com.zedev.boxmusic.repository.ArtistaRepository;
import com.zedev.boxmusic.repository.MusicaRepository;
import com.zedev.boxmusic.service.*;
import com.zedev.boxmusic.util.ConsoleUtils;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;
import java.util.Scanner;

/**
 * Ponto de entrada da aplicação via linha de comando.
 * Permite cadastrar e consultar Artistas, Músicas e Álbuns.
 */

@Component
public class Principal {

    private final Scanner sc;
    private final ArtistaService artistaService;
    private final MusicaService musicaService;
    private final AlbumService albumService;
    private final InformacaoArtistaService informacaoArtistaService;

    public Principal(Scanner sc,
                     ArtistaService artistaService,
                     MusicaService musicaService,
                     AlbumService albumService,
                     InformacaoArtistaService informacaoArtistaService) {
        this.sc = sc;
        this.artistaService = artistaService;
        this.musicaService = musicaService;
        this.albumService = albumService;
        this.informacaoArtistaService = informacaoArtistaService;
    }

    public void exibeMenu() {
        var opcao = -1;
        var menu = """
                1 - Cadastrar Artistas
                2 - Listar Artistas
                3 - Cadastrar Músicas
                4 - Listar Músicas do Artista
                5 - Cadastrar Album
                6 - Listar Albums do Artista
                7 - Buscar dados sobre Artista

                0 - Sair
                """;

        while (opcao != 0) {
            System.out.println(menu);
            opcao = ConsoleUtils.lerInteiro(sc, "Escolhe uma opção: ");

            switch (opcao) {
                case 1 -> artistaService.cadastrarArtista();
                case 2 -> artistaService.listarArtistas();
                case 3 -> musicaService.cadastrarMusica();
                case 4 -> musicaService.listarMusicasPorArtista();
                case 5 -> albumService.cadastrarAlbum();
                case 6 -> albumService.listarAlbumsPorArtista();
                case 7 -> informacaoArtistaService.gerarInformacoesArtista();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida");
            }

            if (opcao != 0) {
                ConsoleUtils.aguardar(500);
                ConsoleUtils.limparTela();
            }
        }
    }
}
