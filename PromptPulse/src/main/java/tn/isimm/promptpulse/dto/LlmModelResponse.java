package tn.isimm.promptpulse.dto;

import tn.isimm.promptpulse.model.LlmModel;

public record LlmModelResponse(Long id, String name, String provider, boolean active) {

    public static LlmModelResponse from(LlmModel model) {
        return new LlmModelResponse(model.getId(), model.getName(), model.getProvider(), model.isActive());
    }
}
