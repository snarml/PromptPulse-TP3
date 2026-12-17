package tn.isimm.promptpulse.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.isimm.promptpulse.model.UsageLog;

public interface UsageLogRepository extends JpaRepository<UsageLog, Long> {

    /** Requête déduite du nom de la méthode : usages d'un ingénieur, du plus récent au plus ancien. */
    List<UsageLog> findByEngineerIdOrderByUsedAtDesc(Long engineerId);

    /** JPQL : on cible la classe UsageLog et ses champs. COALESCE renvoie 0 s'il n'y a aucun usage. */
    @Query("""
            SELECT COALESCE(SUM(u.inputTokens + u.outputTokens), 0)
            FROM UsageLog u
            WHERE u.engineer.id = :engineerId
              AND u.usedAt >= :startOfMonth
              AND u.usedAt < :startOfNextMonth
            """)
    Long sumTokensForPeriod(@Param("engineerId") Long engineerId,
            @Param("startOfMonth") LocalDateTime startOfMonth,
            @Param("startOfNextMonth") LocalDateTime startOfNextMonth);
}
