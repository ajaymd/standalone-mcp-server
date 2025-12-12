package com.example.mcpserver.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Component
public class SpringBootProxyClient {

    private final WebClient client;
    private final String apiKey;

    public SpringBootProxyClient(@Value("${mcp.targetBaseUrl}") String baseUrl,
                                 @Value("${mcp.apiKey}") String apiKey) {
        this.client = WebClient.builder().baseUrl(baseUrl).build();
        this.apiKey = apiKey;
    }

    public Map<String,Object> queryDb(String sql) {
        Map<String,String> body = new HashMap<>();
        body.put("sql", sql);
        return client.post()
                .uri("/db/query")
                .contentType(MediaType.APPLICATION_JSON)
                .header("X-API-KEY", apiKey)
                .body(BodyInserters.fromValue(body))
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }

    public Map<String,Object> readLogs(String path) {
        return client.get()
                .uri(uriBuilder -> uriBuilder.path("/logs")
                        .queryParam("path", path).build())
                .header("X-API-KEY", apiKey)
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }

    public Map<String,Object> callService(String service, Map<String,Object> input) {
        return client.post()
                .uri("/service/" + service)
                .contentType(MediaType.APPLICATION_JSON)
                .header("X-API-KEY", apiKey)
                .body(BodyInserters.fromValue(input))
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }
}
