package tn.isimm.promptpulse.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Un modèle d'IA utilisable par les ingénieurs (ChatGPT, Claude...). */
@Entity
@Table(name = "llm_models")
public class LlmModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String provider;

    @Column(nullable = false)
    private boolean active = true;

    protected LlmModel() {
    }

    public LlmModel(String name, String provider, boolean active) {
        this.name = name;
        this.provider = provider;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getProvider() {
        return provider;
    }

    public boolean isActive() {
        return active;
    }
}
