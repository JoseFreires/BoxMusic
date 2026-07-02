package com.zedev.boxmusic.principal;

import com.zedev.boxmusic.model.Artista;
import com.zedev.boxmusic.model.Genero;
import com.zedev.boxmusic.model.Musica;
import com.zedev.boxmusic.repository.ArtistaRepository;
import com.zedev.boxmusic.repository.MusicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;

@Component
public class Principal {
    Scanner sc = new Scanner(System.in);

    ArtistaRepository artistaRepository;

    MusicaRepository musicaRepository;

    public Principal(ArtistaRepository artistaRepository, MusicaRepository musicaRepository) {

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
                7 - Buscar Música por Artista
                8 - Buscar dados sobre Artista
                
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
                    System.out.println("Em progresso...");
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
}
