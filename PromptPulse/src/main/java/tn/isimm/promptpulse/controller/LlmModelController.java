package tn.isimm.promptpulse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import tn.isimm.promptpulse.dto.LlmModelResponse;
import tn.isimm.promptpulse.service.LlmModelService;

@RestController
public class LlmModelController {

    private final LlmModelService modelService;

    public LlmModelController(LlmModelService modelService) {
        this.modelService = modelService;
    }

    @GetMapping("/api/models")
    public List<LlmModelResponse> getModels() {
        return modelService.getAllModels();
    }
}
