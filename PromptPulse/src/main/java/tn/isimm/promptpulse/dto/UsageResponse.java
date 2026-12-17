package tn.isimm.promptpulse.dto;

import java.time.LocalDateTime;

import tn.isimm.promptpulse.model.UsageLog;

public record UsageResponse(Long id, String engineer, String model, Integer inputTokens,
        Integer outputTokens, Integer totalTokens, String purpose, LocalDateTime usedAt) {

    public static UsageResponse from(UsageLog log) {
        return new UsageResponse(log.getId(), log.getEngineer().getFullName(), log.getModel().getName(),
                log.getInputTokens(), log.getOutputTokens(), log.getInputTokens() + log.getOutputTokens(),
                log.getPurpose(), log.getUsedAt());
    }
}
