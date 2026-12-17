package tn.isimm.promptpulse.mcp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.hibernate.annotations.Immutable;

/** Vue en lecture seule de la table engineers : seulement les colonnes utiles à l'outil. */
@Entity
@Immutable
@Table(name = "engineers")
public class Engineer {

    @Id
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "monthly_token_quota")
    private Long monthlyTokenQuota;

    protected Engineer() {
    }

    public Engineer(Long id, String fullName, Long monthlyTokenQuota) {
        this.id = id;
        this.fullName = fullName;
        this.monthlyTokenQuota = monthlyTokenQuota;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public Long getMonthlyTokenQuota() {
        return monthlyTokenQuota;
    }
}
