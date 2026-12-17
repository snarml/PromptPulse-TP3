package tn.isimm.promptpulse.mcp.tools;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;

import tn.isimm.promptpulse.mcp.model.Engineer;
import tn.isimm.promptpulse.mcp.repository.MonthlyUsageRepository;

class MonthlyUsageToolsTest {

    private final MonthlyUsageRepository repository = mock(MonthlyUsageRepository.class);
    private final MonthlyUsageTools tools = new MonthlyUsageTools(repository);

    @Test
    void renvoieLesChiffresDuMois() {
        when(repository.findByFullNameIgnoreCase("Alex Martin"))
                .thenReturn(List.of(new Engineer(1L, "Alex Martin", 10_000L)));
        when(repository.sumTokensForPeriod(eq(1L), any(), any())).thenReturn(8_500L);

        assertThat(tools.getMonthlyUsage(" Alex Martin "))
                .contains("8500 tokens", "10000 tokens", "85%", "Remaining: 1500", "Near limit");
    }

    @Test
    void neDonneAucunChiffrePourUnInconnu() {
        when(repository.findByFullNameIgnoreCase("Paul Durand")).thenReturn(List.of());
        assertThat(tools.getMonthlyUsage("Paul Durand")).startsWith("No engineer named");
    }
}
