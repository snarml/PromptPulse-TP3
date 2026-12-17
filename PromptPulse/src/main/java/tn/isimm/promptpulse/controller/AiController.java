package tn.isimm.promptpulse.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;
import tn.isimm.promptpulse.dto.AiRequest;
import tn.isimm.promptpulse.dto.AiResponse;
import tn.isimm.promptpulse.service.AiAssistantService;

@RestController
public class AiController {

    private final AiAssistantService assistant;

    public AiController(AiAssistantService assistant) {
        this.assistant = assistant;
    }

    /** Réponse complète, en JSON. */
    @PostMapping("/api/ai/ask")
    public AiResponse ask(@RequestBody AiRequest request) {
        String answer = assistant.ask(request.question(), request.conversationId());
        return new AiResponse(request.conversationId(), answer);
    }

    /** Réponse progressive : la connexion HTTP reste ouverte (Server-Sent Events). */
    @GetMapping(value = "/api/ai/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestParam("question") String question,
            @RequestParam("conversationId") String conversationId) {
        return assistant.stream(question, conversationId);
    }
}
