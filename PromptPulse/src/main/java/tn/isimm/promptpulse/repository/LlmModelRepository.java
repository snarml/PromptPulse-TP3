package tn.isimm.promptpulse.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.isimm.promptpulse.model.LlmModel;

public interface LlmModelRepository extends JpaRepository<LlmModel, Long> {
}
