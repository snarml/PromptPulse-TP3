package tn.isimm.promptpulse.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import tn.isimm.promptpulse.dto.UsageRequest;
import tn.isimm.promptpulse.dto.UsageResponse;
import tn.isimm.promptpulse.model.UsageLog;
import tn.isimm.promptpulse.service.UsageService;

@RestController
public class UsageController {

    private final UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    @GetMapping("/api/usages")
    public List<UsageResponse> getUsages(@RequestParam("engineerId") Long engineerId) {
        return usageService.getUsagesOf(engineerId);
    }

    @PostMapping("/api/usages")
    public ResponseEntity<UsageResponse> createUsage(@RequestBody UsageRequest request) {
        UsageLog log = usageService.recordUsage(request.engineerId(), request.modelId(),
                request.inputTokens(), request.outputTokens(), request.purpose());
        return ResponseEntity.status(HttpStatus.CREATED).body(UsageResponse.from(log));
    }
}
