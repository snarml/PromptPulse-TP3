package tn.isimm.promptpulse.mcp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.hibernate.annotations.Immutable;

/** Vue en lecture seule de la table usage_logs. */
@Entity
@Immutable
@Table(name = "usage_logs")
public class UsageLog {

    @Id
    private Long id;

    @Column(name = "engineer_id")
    private Long engineerId;

    @Column(name = "input_tokens")
    private Integer inputTokens;

    @Column(name = "output_tokens")
    private Integer outputTokens;

    @Column(name = "used_at")
    private LocalDateTime usedAt;

    protected UsageLog() {
    }
}
