package tn.isimm.promptpulse.mcp.tools;

import java.time.YearMonth;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import tn.isimm.promptpulse.mcp.model.Engineer;
import tn.isimm.promptpulse.mcp.repository.MonthlyUsageRepository;

/** Outil publié par le serveur MCP. */
@Component
public class MonthlyUsageTools {

    private static final Logger LOG = LoggerFactory.getLogger(MonthlyUsageTools.class);

    private final MonthlyUsageRepository repository;

    public MonthlyUsageTools(MonthlyUsageRepository repository) {
        this.repository = repository;
    }

    @McpTool(
            name = "getMonthlyUsage",
            description = "Get the real monthly token usage, quota, "
                    + "remaining tokens and status for an engineer "
                    + "from the PromptPulse database",
            annotations = @McpTool.McpAnnotations(readOnlyHint = true, destructiveHint = false, openWorldHint = false))
    public String getMonthlyUsage(
            @McpToolParam(description = "Full name of the engineer", required = true) String engineerName) {
        String name = engineerName == null ? "" : engineerName.trim();
        List<Engineer> matches = repository.findByFullNameIgnoreCase(name);
        if (matches.size() != 1) {
            LOG.info("getMonthlyUsage(\"{}\") -> {} ingénieur(s) trouvé(s)", name, matches.size());
            return matches.isEmpty()
                    ? "No engineer named '" + name + "' exists in the database."
                    : "Several engineers are named '" + name + "'.";
        }

        Engineer engineer = matches.get(0);
        YearMonth month = YearMonth.now();
        long used = repository.sumTokensForPeriod(engineer.getId(),
                month.atDay(1).atStartOfDay(), month.plusMonths(1).atDay(1).atStartOfDay());
        long quota = engineer.getMonthlyTokenQuota();
        long percent = quota == 0 ? 100 : Math.round(used * 100.0 / quota);

        String result = "Engineer: %s. Used this month: %d tokens. Monthly quota: %d tokens. Usage: %d%%. Remaining: %d tokens. Status: %s."
                .formatted(engineer.getFullName(), used, quota, percent, Math.max(0, quota - used),
                        statusFor(used, quota));
        LOG.info("getMonthlyUsage(\"{}\") -> {}", name, result);
        return result;
    }

    static String statusFor(long used, long quota) {
        if (used >= quota) {
            return "Limit reached";
        }
        return used * 100.0 / quota >= 80 ? "Near limit" : "OK";
    }
}
