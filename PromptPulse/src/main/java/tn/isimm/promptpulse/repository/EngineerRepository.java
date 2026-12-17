package tn.isimm.promptpulse.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.isimm.promptpulse.model.Engineer;

/** Spring Data fournit l'implémentation : findAll, findById, save, deleteById... */
public interface EngineerRepository extends JpaRepository<Engineer, Long> {
}
