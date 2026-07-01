package com.zedev.boxmusic.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class ConsultaGeminiGoogle {
    public static String obterInfomacoesArtista(String texto) {
        Client client = Client.builder().apiKey(System.getenv("GEMINI_APIKEY")).build();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3-flash-preview",
                        "Faça uma breve descrição do seguinte artista, " +
                                "não pergunte mais nada, apenas faça: " + texto,
                        null);

        return response.text();
    }
}
