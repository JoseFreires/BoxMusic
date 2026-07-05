package com.zedev.boxmusic.service;

import com.zedev.boxmusic.model.Album;
import com.zedev.boxmusic.model.Artista;
import com.zedev.boxmusic.repository.AlbumRepository;
import com.zedev.boxmusic.repository.MusicaRepository;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AlbumService {
    private final AlbumRepository albumRepository;
    private final MusicaRepository musicaRepository;
    private final ArtistaService artistaService;
    private final Scanner sc;

    public AlbumService(AlbumRepository albumRepository, MusicaRepository musicaRepository,
                        ArtistaService artistaService, Scanner sc) {
        this.albumRepository = albumRepository;
        this.musicaRepository = musicaRepository;
        this.artistaService = artistaService;
        this.sc = sc;
    }

    public void cadastrarAlbum() {
        System.out.println("--- Preencha as informações do álbum ---");
        System.out.print("Título: ");
        var titulo = sc.nextLine();
        System.out.print("Ano de Lançamento: ");
        var anoLancamento = Integer.parseInt(sc.nextLine());

        System.out.println("Digite o artista:");
        var artistaEscolhido = artistaService.selecionarArtista();
        if (artistaEscolhido.isEmpty()) return;

        Album album = new Album(titulo, anoLancamento, artistaEscolhido.get());
        album = albumRepository.save(album);

        System.out.println("Deseja cadastrar as músicas dele? (S/N)");
        if (sc.nextLine().equalsIgnoreCase("S")) {
            vincularMusicasAoAlbum(album, artistaEscolhido.get());
        }

        System.out.println("O álbum " + album.getTitulo() + " foi criado com sucesso!");
        System.out.println(album);
    }

    private void vincularMusicasAoAlbum(Album album, Artista artista) {
        var musicasArtista = musicaRepository.buscarPorArtista(artista);
        System.out.println("Músicas de " + artista.getNome() + ":");
        musicasArtista.forEach(m -> System.out.println(m.getTitulo()));

        System.out.println("Deseja adicionar alguma dessas músicas no álbum? (S/N)");
        var respostaLoop = sc.nextLine();

        while (!respostaLoop.equalsIgnoreCase("N")) {
            System.out.print("Digite qual música deseja adicionar: ");
            var musicaAtual = sc.nextLine();

            musicasArtista.stream()
                    .filter(m -> m.getTitulo().equalsIgnoreCase(musicaAtual))
                    .findAny()
                    .ifPresentOrElse(musica -> {
                        album.adicionarMusica(musica);
                        musicaRepository.save(musica);
                        System.out.println(musica.getTitulo() + " foi adicionada!");
                    }, () -> System.out.println("Música não encontrada."));

            System.out.println("Deseja adicionar outra música? (S/N)");
            respostaLoop = sc.nextLine();
        }
    }

    public void listarAlbumsPorArtista() {
        System.out.println("Os álbuns de qual artista deseja visualizar?");
        var artistaEscolhido = artistaService.selecionarArtista();
        if (artistaEscolhido.isEmpty()) return;

        var albumsDoArtista = albumRepository.findByArtistaPrincipal(artistaEscolhido.get());
        if (albumsDoArtista.isEmpty()) {
            System.out.println("Nenhum álbum encontrado para esse artista.");
        } else {
            System.out.println("--- Álbuns de " + artistaEscolhido.get().getNome() + " ---");
            albumsDoArtista.forEach(System.out::println);
        }
    }
}
