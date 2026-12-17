package tn.isimm.promptpulse.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import tn.isimm.promptpulse.exception.AssistantUnavailableException;

/** Relie la question de l'utilisateur au modèle local, à la mémoire et aux outils MCP. */
@Service
public class AiAssistantService {

    private static final String SYSTEM_PROMPT = """
            Vous êtes l'assistant de PromptPulse. Répondez en français, en une phrase.
            Question sur les tokens, la consommation ou le quota d'un ingénieur : appelez toujours \
            l'outil getMonthlyUsage avec son nom complet, puis donnez les chiffres reçus.
            Autre message : répondez normalement, sans outil. Si l'utilisateur donne son prénom, saluez-le.""";

    private final ChatClient chatClient;
    private final SyncMcpToolCallbackProvider tools;

    public AiAssistantService(ChatClient.Builder builder, SessionService sessions,
            SyncMcpToolCallbackProvider tools) {
        // La mémoire est raccordée une fois pour toutes au client
        this.chatClient = builder
                .defaultAdvisors(SessionAdvisors.builder(sessions).build())
                .build();
        this.tools = tools;
    }

    /** Réponse complète : on attend la fin de la génération. */
    public String ask(String question, String conversationId) {
        check(question, conversationId);
        try {
            return prepare(question, conversationId).call().content();
        } catch (RuntimeException ex) {
            throw new AssistantUnavailableException(ex);
        }
    }

    /** Réponse progressive : chaque fragment est publié dès qu'il est produit. */
    public Flux<String> stream(String question, String conversationId) {
        check(question, conversationId);
        return Flux.defer(() -> prepare(question, conversationId).stream().content())
                .onErrorMap(AssistantUnavailableException::new);
    }

    private ChatClient.ChatClientRequestSpec prepare(String question, String conversationId) {
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(question)
                .tools(tools)
                .advisors(SessionAdvisors.session(conversationId));
    }

    private static void check(String question, String conversationId) {
        if (question == null || question.isBlank()) {
            throw new IllegalArgumentException("La question est obligatoire.");
        }
        if (conversationId == null || conversationId.isBlank()) {
            throw new IllegalArgumentException("Le conversationId est obligatoire.");
        }
    }
}
