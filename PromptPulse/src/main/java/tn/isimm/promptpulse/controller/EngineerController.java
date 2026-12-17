package tn.isimm.promptpulse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import tn.isimm.promptpulse.dto.EngineerResponse;
import tn.isimm.promptpulse.dto.QuotaResponse;
import tn.isimm.promptpulse.service.EngineerService;

@RestController
public class EngineerController {

    private final EngineerService engineerService;

    public EngineerController(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    @GetMapping("/api/engineers")
    public List<EngineerResponse> getEngineers() {
        return engineerService.getAllEngineers();
    }

    @GetMapping("/api/engineers/{id}")
    public EngineerResponse getEngineer(@PathVariable("id") Long id) {
        return engineerService.getEngineer(id);
    }

    @GetMapping("/api/engineers/{id}/quota")
    public QuotaResponse getQuota(@PathVariable("id") Long id) {
        return engineerService.getEngineerQuota(id);
    }
}
