package br.com.alura.screensound.service;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.errors.OpenAIException;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatGPTService {

    private final OpenAIClient client;

    public ChatGPTService() {
        this.client = OpenAIOkHttpClient.fromEnv();
    }

    public String obterInformacao(String texto) {
        try{
            ChatCompletionCreateParams params =
                    ChatCompletionCreateParams.builder()
                            .model("gpt-4o-mini")
                            .addUserMessage("Me fale sobre o artista: " + texto)
                            .build();

            var response = client.chat()
                    .completions()
                    .create(params);

            return response.choices()
                    .get(0)
                    .message()
                    .content()
                    .orElse("Sem resposta");
        } catch(OpenAIException e){
            return "Erro na OpenAI: " + e.getMessage();
        }

    }

}
