package com.zedev.boxmusic.principal;

import com.zedev.boxmusic.model.Artista;
import com.zedev.boxmusic.model.Genero;
import com.zedev.boxmusic.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Principal {
    Scanner sc = new Scanner(System.in);

    ArtistaRepository artistaRepository;

    public Principal(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }
    
    public void exibeMenu() {
        var opcao = -1;
        var menu = """
                1 - Cadastrar Artistas
                2 - Listar Artistas
                3 - Cadastrar Músicas
                4 - Listar Músicas
                5 - Cadastrar album
                6 - Listar Albums
                7 - Buscar música por Artista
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
                    System.out.println("Em progresso...");
                case 4:
                    System.out.println("Em progresso...");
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
    }

    private void listarArtistas(){

    }
}
