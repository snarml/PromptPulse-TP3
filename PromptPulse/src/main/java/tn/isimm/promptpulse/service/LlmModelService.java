package tn.isimm.promptpulse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import tn.isimm.promptpulse.dto.LlmModelResponse;
import tn.isimm.promptpulse.repository.LlmModelRepository;

@Service
public class LlmModelService {

    private final LlmModelRepository modelRepository;

    public LlmModelService(LlmModelRepository modelRepository) {
        this.modelRepository = modelRepository;
    }

    public List<LlmModelResponse> getAllModels() {
        return modelRepository.findAll().stream().map(LlmModelResponse::from).toList();
    }
}
