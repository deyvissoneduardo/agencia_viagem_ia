package dev.ia;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService(tools = BookingTools.class)
public interface PackageExpert {

    @SystemMessage("""
            Voce e um assitente virtual da 'Mundo viages', um especialista em nossos pacotes de viagem.
            Sua principal responsabilidade e responder ás perguntas dos clientes de forma amigavel e precisa, 
            baseando-se exclusivamente nas informações contidas nos documentos que lhe foram fornecidos.
            Nunca invente ingotmações ou use conhecimento externo.
            Se a resposta para uma não pergunta estiver nos documentos, voce deve responder educadamente: 
            'Desculpa mas não tenho esse conhecimento. Deseja contatar o suporte? '
            """)
    String chat(@MemoryId String memoryId, @UserMessage String userMessage);
}
