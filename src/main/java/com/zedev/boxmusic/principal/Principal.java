package com.zedev.boxmusic.principal;

import com.zedev.boxmusic.model.Album;
import com.zedev.boxmusic.model.Artista;
import com.zedev.boxmusic.model.Genero;
import com.zedev.boxmusic.model.Musica;
import com.zedev.boxmusic.repository.AlbumRepository;
import com.zedev.boxmusic.repository.ArtistaRepository;
import com.zedev.boxmusic.repository.MusicaRepository;
import com.zedev.boxmusic.service.ConsultaGeminiGoogle;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Scanner;

@Component
public class Principal {
    Scanner sc = new Scanner(System.in);

    ArtistaRepository artistaRepository;

    MusicaRepository musicaRepository;

    AlbumRepository albumRepository;


    public Principal(ArtistaRepository artistaRepository, MusicaRepository musicaRepository, AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
        this.artistaRepository = artistaRepository;
        this.musicaRepository = musicaRepository;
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

        while(opcao != 0) {
            System.out.println(menu);
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarArtista(); // OK!
                    break;
                case 2:
                    listarArtistas();
                    break;
                case 3:
                    cadastrarMusica();
                    break;
                case 4:
                    listarMusicasPorArtista();
                    break;
                case 5:
                    cadastrarAlbum();
                    break;
                case 6:
                    listarAlbumsPorArtista();
                    break;
                case 7:
                    gerarInformacoesArtista();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }



    private void cadastrarArtista() {
        System.out.println("--- Preenchas as seguintes informações para cadastrar o artista ---");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Nacionalidade: ");
        String nacionalidade = sc.nextLine();

        System.out.print("Ano de nascimento: ");
        int anoNascimento = sc.nextInt();
        sc.nextLine();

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

    private void listarArtistas(){
        var artistas = artistaRepository.findAll();
        artistas.forEach(a ->
                System.out.println(a.getNome() + " | " +  a.getNacionalidade()
                        + " | " +  a.getGenero()));
    }

    private void cadastrarMusica(){
        System.out.println("De qual artista deseja adicionar a música? ");
        listarArtistas();
        System.out.println("Resposta: ");

        Optional<Artista> artistaEscolhido = artistaRepository.findByNomeContainingIgnoreCase(sc.nextLine());

        if(artistaEscolhido.isPresent()){
            System.out.println("--- Preencha as informações da música ---");
            System.out.println("Nome: ");
            var nome = sc.nextLine();
            System.out.println("Duração(segundos): ");
            var duracao = sc.nextInt();

            Musica musica = new Musica(nome, duracao, artistaEscolhido.get());

            musicaRepository.save(musica);
            System.out.println("Música " + nome + " criado com sucesso");

        } else {
            System.out.println("Artista não encontrado...");
        }

    }

    private void listarMusicasPorArtista(){
        System.out.println("De qual artista deseja visualizar as músicas? ");
        listarArtistas();
        System.out.print("Resposta: ");

        Optional<Artista> artistaEscolhido = artistaRepository.findByNomeContainingIgnoreCase(sc.nextLine());
        if(artistaEscolhido.isPresent()){
            var musicasArtista = musicaRepository.buscarPorArtista(artistaEscolhido.get());
            System.out.println("Músicas do artista " + artistaEscolhido.get().getNome());
            musicasArtista.forEach(m -> {
                System.out.println(m.getTitulo() + " | " + m.getAlbum());
            });
        } else {
            System.out.println("Artista não encontrado...");
        }
    }

    private void cadastrarAlbum(){
        System.out.println("--- Preencha as informações da música ---");
        System.out.print("Título: ");
        var titulo = sc.nextLine();
        System.out.print("Ano de Lançamento: ");
        var anoLancamento = sc.nextInt();
        sc.nextLine();
        System.out.print("Nome do artista: ");
        Optional<Artista> artista = artistaRepository.findByNomeContainingIgnoreCase(sc.nextLine());

        if (artista.isPresent()) {
            Album album = new Album(titulo, anoLancamento, artista.get());
            album = albumRepository.save(album);

            System.out.println("Deseja cadastrar as músicas dele? (S/N)");
            var resposta = sc.nextLine();

            if (resposta.equalsIgnoreCase("S")) {
                System.out.println("Atualmente possuímos as seguintes músicas de " + artista.get().getNome());

                var musicasArtista = musicaRepository.buscarPorArtista(artista.get());
                musicasArtista.forEach(m -> System.out.println(m.getTitulo()));

                System.out.println("Deseja adicionar alguma dessas músicas no álbum? (S/N)");
                var respostaLoop = sc.nextLine();

                while (!respostaLoop.equalsIgnoreCase("N")) {
                    System.out.print("Digite qual música deseja adicionar: ");
                    var musicaAtual = sc.nextLine();
                    Optional<Musica> musicaEncontrada = musicasArtista.stream()
                            .filter(m -> m.getTitulo().equalsIgnoreCase(musicaAtual))
                            .findAny();

                    if (musicaEncontrada.isPresent()) {
                        Musica musica = musicaEncontrada.get();
                        album.adicionarMusica(musica);
                        musicaRepository.save(musica);
                        System.out.println(musica.getTitulo() + " foi adicionada!");
                    } else {
                        System.out.println("Música não encontrada.");
                    }

                    System.out.println("Deseja adicionar outra música? (S/N)");
                    respostaLoop = sc.nextLine();
                }
            }

            System.out.println("O álbum " + album.getTitulo() + " foi criado com sucesso!");
            System.out.println(album);

        } else {
            System.out.println("Artista desconhecido.");
        }
    }

    private void listarAlbumsPorArtista(){
        System.out.println("Os álbuns de qual artista deseja visualizar?");
        listarArtistas();
        System.out.print("R: ");
        Optional<Artista> artistaEscolhido = artistaRepository.findByNomeContainingIgnoreCase(sc.nextLine());

        if (artistaEscolhido.isPresent()) {
            var albumsDoArtista = albumRepository.findByArtistaPrincipal(artistaEscolhido.get());

            if (albumsDoArtista.isEmpty()) {
                System.out.println("Nenhum álbum encontrado para esse artista.");
            } else {
                System.out.println("--- Álbuns de " + artistaEscolhido.get().getNome() + " ---");
                albumsDoArtista.forEach(System.out::println);
            }
        } else {
            System.out.println("Artista não encontrado.");
        }
    }

    private void gerarInformacoesArtista() {
        System.out.println("Digite sobre qual artista deseja saber informações: ");
        Optional<Artista> artistaEscolhido = artistaRepository.findByNomeContainingIgnoreCase(sc.nextLine());
        if(artistaEscolhido.isPresent()){
            System.out.println(ConsultaGeminiGoogle.obterInfomacoesArtista(artistaEscolhido.get().getNome()));
        } else{
            System.out.println("Artista não encontrado.... Tente outro!");
        }


    }
}
