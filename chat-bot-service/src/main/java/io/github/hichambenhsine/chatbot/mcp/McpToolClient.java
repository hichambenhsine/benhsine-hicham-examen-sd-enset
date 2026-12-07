package io.github.hichambenhsine.chatbot.mcp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/**
 * Client MCP (Model Context Protocol) simplifie : expose des outils de lecture
 * qui interrogent la partie query des micro-services metier via la passerelle.
 */
@Component
public class McpToolClient {

    private final RestClient restClient;

    public McpToolClient(RestClient.Builder builder,
                         @Value("${banque.gateway-base-url:http://localhost:8080}") String gatewayBaseUrl) {
        this.restClient = builder.baseUrl(gatewayBaseUrl).build();
    }

    public List<Map<String, Object>> listBeneficiaries() {
        return restClient.get()
                .uri("/beneficiary-service/queries/beneficiaries")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {});
    }

    public Map<String, Object> getBeneficiary(String id) {
        return restClient.get()
                .uri("/beneficiary-service/queries/beneficiaries/{id}", id)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
    }

    public List<Map<String, Object>> listTransfers() {
        return restClient.get()
                .uri("/transfer-service/queries/transfers")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {});
    }

    public Map<String, Object> getTransfer(String id) {
        return restClient.get()
                .uri("/transfer-service/queries/transfers/{id}", id)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
    }
}
