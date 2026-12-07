package io.github.hichambenhsine.chatbot.service;

import io.github.hichambenhsine.chatbot.mcp.McpToolClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class ChatBotService {

    private final McpToolClient mcpToolClient;

    public ChatBotService(McpToolClient mcpToolClient) {
        this.mcpToolClient = mcpToolClient;
    }

    public Map<String, Object> chat(String message) {
        String q = message == null ? "" : message.toLowerCase(Locale.ROOT);
        try {
            if (q.contains("beneficiaire") || q.contains("bénéficiaire")) {
                if (q.matches(".*\\b[0-9a-f\\-]{8,}\\b.*")) {
                    String id = extractId(q);
                    return Map.of("tool", "getBeneficiary", "result", mcpToolClient.getBeneficiary(id));
                }
                List<Map<String, Object>> list = mcpToolClient.listBeneficiaries();
                return Map.of("tool", "listBeneficiaries", "count", list.size(), "result", list);
            }
            if (q.contains("virement") || q.contains("transfer")) {
                if (q.matches(".*\\b[0-9a-f\\-]{8,}\\b.*")) {
                    String id = extractId(q);
                    return Map.of("tool", "getTransfer", "result", mcpToolClient.getTransfer(id));
                }
                List<Map<String, Object>> list = mcpToolClient.listTransfers();
                return Map.of("tool", "listTransfers", "count", list.size(), "result", list);
            }
            return Map.of(
                    "message", "Je peux vous aider a consulter les beneficiaires et les virements. "
                            + "Exemples : 'liste des beneficiaires', 'liste des virements', 'virement <id>'.",
                    "availableTools", List.of("listBeneficiaries", "getBeneficiary", "listTransfers", "getTransfer")
            );
        } catch (Exception e) {
            return Map.of("error", "Impossible de contacter les services metier via MCP", "details", e.getMessage());
        }
    }

    private String extractId(String q) {
        return q.replaceAll(".*?([0-9a-fA-F\\-]{8,}).*", "$1");
    }
}
