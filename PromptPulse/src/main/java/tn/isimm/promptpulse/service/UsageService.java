package tn.isimm.promptpulse.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.isimm.promptpulse.dto.UsageResponse;
import tn.isimm.promptpulse.exception.ResourceNotFoundException;
import tn.isimm.promptpulse.model.Engineer;
import tn.isimm.promptpulse.model.LlmModel;
import tn.isimm.promptpulse.model.UsageLog;
import tn.isimm.promptpulse.repository.EngineerRepository;
import tn.isimm.promptpulse.repository.LlmModelRepository;
import tn.isimm.promptpulse.repository.UsageLogRepository;

/** Règles métier de l'enregistrement d'un usage. */
@Service
public class UsageService {

    private final EngineerRepository engineerRepository;
    private final LlmModelRepository modelRepository;
    private final UsageLogRepository usageLogRepository;

    public UsageService(EngineerRepository engineerRepository,
            LlmModelRepository modelRepository,
            UsageLogRepository usageLogRepository) {
        this.engineerRepository = engineerRepository;
        this.modelRepository = modelRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @Transactional
    public UsageLog recordUsage(Long engineerId, Long modelId, Integer inputTokens,
            Integer outputTokens, String purpose) {
        // 1. Vérifier les valeurs reçues
        if (engineerId == null || modelId == null) {
            throw new IllegalArgumentException("L'ingénieur et le modèle sont obligatoires.");
        }
        if (inputTokens == null || outputTokens == null || inputTokens < 0 || outputTokens < 0) {
            throw new IllegalArgumentException("Les tokens doivent être positifs ou nuls.");
        }
        if (purpose == null || purpose.isBlank()) {
            throw new IllegalArgumentException("Le motif est obligatoire.");
        }

        // 2. Vérifier que les références existent et sont actives
        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() -> new ResourceNotFoundException("Ingénieur introuvable : " + engineerId));
        LlmModel model = modelRepository.findById(modelId)
                .orElseThrow(() -> new ResourceNotFoundException("Modèle introuvable : " + modelId));
        if (!engineer.isActive()) {
            throw new IllegalArgumentException("L'ingénieur est inactif.");
        }
        if (!model.isActive()) {
            throw new IllegalArgumentException("Le modèle est inactif.");
        }

        // 3. Enregistrer
        UsageLog log = new UsageLog(engineer, model, inputTokens, outputTokens,
                purpose.trim(), LocalDateTime.now());
        return usageLogRepository.save(log);
    }

    @Transactional(readOnly = true)
    public List<UsageResponse> getUsagesOf(Long engineerId) {
        if (!engineerRepository.existsById(engineerId)) {
            throw new ResourceNotFoundException("Ingénieur introuvable : " + engineerId);
        }
        return usageLogRepository.findByEngineerIdOrderByUsedAtDesc(engineerId).stream()
                .map(UsageResponse::from).toList();
    }
}
