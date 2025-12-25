package dev.ia;

import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface TravelAgentAssistant {

    /**
     * O metodo chat recebe a mensagem do usuairo e retorna a resposta do LLM
     * @param userMessage a mensagem do usuairo
     * @return a resposta gerada pelo modelo de longuagem
     */
    String chat(String userMessage);
}
