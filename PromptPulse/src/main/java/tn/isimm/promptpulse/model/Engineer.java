package tn.isimm.promptpulse.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/** Un ingénieur = une ligne de la table engineers. */
@Entity
@Table(name = "engineers")
public class Engineer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String team;

    @Column(name = "monthly_token_quota", nullable = false)
    private Long monthlyTokenQuota;

    @Column(nullable = false)
    private boolean active = true;

    /** Côté inverse : la clé étrangère est portée par UsageLog.engineer. */
    @OneToMany(mappedBy = "engineer")
    private List<UsageLog> usageLogs = new ArrayList<>();

    /** Côté propriétaire : décrit la table d'association engineer_models. */
    @ManyToMany
    @JoinTable(
            name = "engineer_models",
            joinColumns = @JoinColumn(name = "engineer_id"),
            inverseJoinColumns = @JoinColumn(name = "model_id"))
    private List<LlmModel> availableModels = new ArrayList<>();

    /** Constructeur sans argument exigé par JPA. */
    protected Engineer() {
    }

    public Engineer(String fullName, String team, Long monthlyTokenQuota, boolean active) {
        this.fullName = fullName;
        this.team = team;
        this.monthlyTokenQuota = monthlyTokenQuota;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getTeam() {
        return team;
    }

    public Long getMonthlyTokenQuota() {
        return monthlyTokenQuota;
    }

    public boolean isActive() {
        return active;
    }

    public List<UsageLog> getUsageLogs() {
        return usageLogs;
    }

    public List<LlmModel> getAvailableModels() {
        return availableModels;
    }
}
