package tn.isimm.promptpulse.config;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import tn.isimm.promptpulse.model.Engineer;
import tn.isimm.promptpulse.model.LlmModel;
import tn.isimm.promptpulse.model.UsageLog;
import tn.isimm.promptpulse.repository.EngineerRepository;
import tn.isimm.promptpulse.repository.LlmModelRepository;
import tn.isimm.promptpulse.repository.UsageLogRepository;

/** Insère un petit jeu de données au premier lancement, uniquement si la base est vide. */
@Component
public class DataInitializer implements CommandLineRunner {

    private final EngineerRepository engineers;
    private final LlmModelRepository models;
    private final UsageLogRepository usages;

    public DataInitializer(EngineerRepository engineers, LlmModelRepository models, UsageLogRepository usages) {
        this.engineers = engineers;
        this.models = models;
        this.usages = usages;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (engineers.count() > 0 || models.count() > 0) {
            return;
        }
        LlmModel chatGpt = models.save(new LlmModel("ChatGPT", "OpenAI", true));
        LlmModel claude = models.save(new LlmModel("Claude", "Anthropic", true));
        LlmModel oldModel = models.save(new LlmModel("GPT-3", "OpenAI", false));

        Engineer alex = new Engineer("Alex Martin", "Backend", 10_000L, true);
        alex.getAvailableModels().addAll(List.of(chatGpt, claude));
        Engineer nour = new Engineer("Nour Ben Ali", "Data", 20_000L, true);
        nour.getAvailableModels().addAll(List.of(chatGpt, claude));
        Engineer sami = new Engineer("Sami Gharbi", "Frontend", 5_000L, false);
        sami.getAvailableModels().add(oldModel);
        engineers.saveAll(List.of(alex, nour, sami));

        LocalDateTime now = LocalDateTime.now();
        usages.saveAll(List.of(
                new UsageLog(alex, chatGpt, 3_500, 1_500, "Génération de tests unitaires", now),
                new UsageLog(alex, claude, 2_000, 1_500, "Revue de code", now),
                // Usage du mois précédent : il ne doit pas entrer dans le total du mois
                new UsageLog(alex, claude, 4_000, 2_000, "Documentation", now.minusMonths(1)),
                new UsageLog(nour, chatGpt, 3_000, 2_000, "Analyse de données", now),
                new UsageLog(nour, claude, 1_200, 800, "Requêtes SQL", now)));
    }
}
