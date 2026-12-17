package tn.isimm.promptpulse.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import tn.isimm.promptpulse.exception.ResourceNotFoundException;
import tn.isimm.promptpulse.model.Engineer;
import tn.isimm.promptpulse.model.LlmModel;
import tn.isimm.promptpulse.model.UsageLog;
import tn.isimm.promptpulse.repository.EngineerRepository;
import tn.isimm.promptpulse.repository.LlmModelRepository;
import tn.isimm.promptpulse.repository.UsageLogRepository;

/** Teste les règles métier sans base de données : les repositories sont simulés. */
class UsageServiceTest {

    private final EngineerRepository engineers = mock(EngineerRepository.class);
    private final LlmModelRepository models = mock(LlmModelRepository.class);
    private final UsageLogRepository usages = mock(UsageLogRepository.class);
    private final UsageService service = new UsageService(engineers, models, usages);

    @Test
    void enregistreUnUsageValide() {
        givenEngineer(true);
        givenModel(true);
        when(usages.save(any(UsageLog.class))).thenAnswer(call -> call.getArgument(0));

        UsageLog log = service.recordUsage(1L, 1L, 1000, 500, " Test du quota ");

        assertThat(log.getInputTokens() + log.getOutputTokens()).isEqualTo(1500);
        assertThat(log.getPurpose()).isEqualTo("Test du quota");
        verify(usages).save(log);
    }

    @Test
    void refuseLesTokensNegatifs() {
        assertThatThrownBy(() -> service.recordUsage(1L, 1L, -1, 500, "Test"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Les tokens doivent être positifs ou nuls.");
        verify(usages, never()).save(any());
    }

    @Test
    void refuseUnMotifVide() {
        assertThatThrownBy(() -> service.recordUsage(1L, 1L, 10, 10, "  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void signaleUnIngenieurInconnu() {
        when(engineers.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.recordUsage(99L, 1L, 10, 10, "Test"))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void refuseUnIngenieurOuUnModeleInactif() {
        givenEngineer(false);
        givenModel(true);
        assertThatThrownBy(() -> service.recordUsage(1L, 1L, 10, 10, "Test"))
                .hasMessage("L'ingénieur est inactif.");

        givenEngineer(true);
        givenModel(false);
        assertThatThrownBy(() -> service.recordUsage(1L, 1L, 10, 10, "Test"))
                .hasMessage("Le modèle est inactif.");
    }

    private void givenEngineer(boolean active) {
        when(engineers.findById(1L)).thenReturn(Optional.of(new Engineer("Alex Martin", "Backend", 10_000L, active)));
    }

    private void givenModel(boolean active) {
        when(models.findById(1L)).thenReturn(Optional.of(new LlmModel("ChatGPT", "OpenAI", active)));
    }
}
