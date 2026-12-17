package tn.isimm.promptpulse.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import tn.isimm.promptpulse.dto.QuotaResponse;
import tn.isimm.promptpulse.model.Engineer;
import tn.isimm.promptpulse.repository.EngineerRepository;
import tn.isimm.promptpulse.repository.UsageLogRepository;

class EngineerServiceTest {

    @Test
    void calculeLeQuotaRestantEtLeStatut() {
        EngineerRepository engineers = mock(EngineerRepository.class);
        UsageLogRepository usages = mock(UsageLogRepository.class);
        when(engineers.findById(1L)).thenReturn(Optional.of(new Engineer("Alex Martin", "Backend", 10_000L, true)));
        when(usages.sumTokensForPeriod(eq(1L), any(), any())).thenReturn(8_500L);

        QuotaResponse quota = new EngineerService(engineers, usages).getEngineerQuota(1L);

        assertThat(quota.remainingTokens()).isEqualTo(1_500L);
        assertThat(quota.usagePercent()).isEqualTo(85.0);
        assertThat(quota.status()).isEqualTo("Near limit");
    }

    @Test
    void changeDeStatutAuxSeuils() {
        assertThat(EngineerService.statusFor(7_999, 10_000)).isEqualTo("OK");
        assertThat(EngineerService.statusFor(8_000, 10_000)).isEqualTo("Near limit");
        assertThat(EngineerService.statusFor(10_000, 10_000)).isEqualTo("Limit reached");
    }
}
