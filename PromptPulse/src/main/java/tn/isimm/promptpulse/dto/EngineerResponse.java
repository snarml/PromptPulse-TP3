package tn.isimm.promptpulse.dto;

import java.util.List;

import tn.isimm.promptpulse.model.Engineer;
import tn.isimm.promptpulse.model.LlmModel;

/** Champs simples d'un ingénieur ; les liens JPA restent dans l'entité. */
public record EngineerResponse(Long id, String fullName, String team, Long monthlyTokenQuota,
        boolean active, List<String> availableModels) {

    public static EngineerResponse from(Engineer engineer) {
        return new EngineerResponse(engineer.getId(), engineer.getFullName(), engineer.getTeam(),
                engineer.getMonthlyTokenQuota(), engineer.isActive(),
                engineer.getAvailableModels().stream().map(LlmModel::getName).toList());
    }
}
