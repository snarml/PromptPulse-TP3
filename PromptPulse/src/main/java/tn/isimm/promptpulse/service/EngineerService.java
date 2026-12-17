package tn.isimm.promptpulse.service;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.isimm.promptpulse.dto.EngineerResponse;
import tn.isimm.promptpulse.dto.QuotaResponse;
import tn.isimm.promptpulse.exception.ResourceNotFoundException;
import tn.isimm.promptpulse.model.Engineer;
import tn.isimm.promptpulse.repository.EngineerRepository;
import tn.isimm.promptpulse.repository.UsageLogRepository;

@Service
@Transactional(readOnly = true)
public class EngineerService {

    private static final double NEAR_LIMIT_PERCENT = 80.0;

    private final EngineerRepository engineerRepository;
    private final UsageLogRepository usageLogRepository;

    public EngineerService(EngineerRepository engineerRepository, UsageLogRepository usageLogRepository) {
        this.engineerRepository = engineerRepository;
        this.usageLogRepository = usageLogRepository;
    }

    public List<EngineerResponse> getAllEngineers() {
        return engineerRepository.findAll().stream().map(EngineerResponse::from).toList();
    }

    public EngineerResponse getEngineer(Long id) {
        return EngineerResponse.from(findEngineer(id));
    }

    public QuotaResponse getEngineerQuota(Long id) {
        Engineer engineer = findEngineer(id);
        YearMonth month = YearMonth.now();
        LocalDateTime start = month.atDay(1).atStartOfDay();
        LocalDateTime end = month.plusMonths(1).atDay(1).atStartOfDay();

        long used = usageLogRepository.sumTokensForPeriod(id, start, end);
        long quota = engineer.getMonthlyTokenQuota();
        double percent = quota == 0 ? 100.0 : Math.round(used * 1000.0 / quota) / 10.0;

        return new QuotaResponse(id, engineer.getFullName(), quota, used,
                Math.max(0, quota - used), percent, statusFor(used, quota));
    }

    static String statusFor(long used, long quota) {
        if (used >= quota) {
            return "Limit reached";
        }
        return used * 100.0 / quota >= NEAR_LIMIT_PERCENT ? "Near limit" : "OK";
    }

    private Engineer findEngineer(Long id) {
        return engineerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingénieur introuvable : " + id));
    }
}
