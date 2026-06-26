package br.com.alura.screensound.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final ChatClient chatClient;

    public GeminiService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String pesquisarDadosDoArtista (String nome) {
        return chatClient.prompt()
                .user("Fale sobre o artista musical: " + nome)
                .call()
                .content();
    }


}
