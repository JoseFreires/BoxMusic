package com.zedev.boxmusic.service;

import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class InformacaoArtistaService {
    private final ArtistaService artistaService;
    private final Scanner sc;

    public InformacaoArtistaService(ArtistaService artistaService, Scanner sc) {
        this.artistaService = artistaService;
        this.sc = sc;
    }

    public void gerarInformacoesArtista() {
        System.out.println("Digite sobre qual artista deseja saber informações:");
        var artistaEscolhido = artistaService.selecionarArtista();
        if (artistaEscolhido.isEmpty()) return;

        System.out.println(ConsultaGeminiGoogle.obterInfomacoesArtista(artistaEscolhido.get().getNome()));
    }


}
