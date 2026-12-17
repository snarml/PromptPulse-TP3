package tn.isimm.promptpulse.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** Une utilisation d'un modèle par un ingénieur. Porte les deux clés étrangères. */
@Entity
@Table(name = "usage_logs")
public class UsageLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "engineer_id", nullable = false)
    private Engineer engineer;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id", nullable = false)
    private LlmModel model;

    @Column(name = "input_tokens", nullable = false)
    private Integer inputTokens;

    @Column(name = "output_tokens", nullable = false)
    private Integer outputTokens;

    @Column(nullable = false)
    private String purpose;

    @Column(name = "used_at", nullable = false)
    private LocalDateTime usedAt;

    protected UsageLog() {
    }

    public UsageLog(Engineer engineer, LlmModel model, Integer inputTokens,
            Integer outputTokens, String purpose, LocalDateTime usedAt) {
        this.engineer = engineer;
        this.model = model;
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.purpose = purpose;
        this.usedAt = usedAt;
    }

    public Long getId() {
        return id;
    }

    public Engineer getEngineer() {
        return engineer;
    }

    public LlmModel getModel() {
        return model;
    }

    public Integer getInputTokens() {
        return inputTokens;
    }

    public Integer getOutputTokens() {
        return outputTokens;
    }

    public String getPurpose() {
        return purpose;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }
}
