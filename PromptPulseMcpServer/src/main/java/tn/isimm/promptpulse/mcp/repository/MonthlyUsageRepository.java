package tn.isimm.promptpulse.mcp.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import tn.isimm.promptpulse.mcp.model.Engineer;

/** Étend Repository (et non JpaRepository) : aucune méthode save ou delete n'est disponible. */
public interface MonthlyUsageRepository extends Repository<Engineer, Long> {

    List<Engineer> findByFullNameIgnoreCase(String fullName);

    @Query("""
            SELECT COALESCE(SUM(u.inputTokens + u.outputTokens), 0)
            FROM UsageLog u
            WHERE u.engineerId = :engineerId
              AND u.usedAt >= :startOfMonth
              AND u.usedAt < :startOfNextMonth
            """)
    Long sumTokensForPeriod(@Param("engineerId") Long engineerId,
            @Param("startOfMonth") LocalDateTime startOfMonth,
            @Param("startOfNextMonth") LocalDateTime startOfNextMonth);
}
