package tn.isimm.promptpulse.dto;

/** Corps JSON attendu par POST /api/ai/ask. */
public record AiRequest(String question, String conversationId) {
}
