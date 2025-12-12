package com.example.mcpserver.controller;

import com.example.mcpserver.model.ToolRequest;
import com.example.mcpserver.model.ToolResponse;
import com.example.mcpserver.service.ToolManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketMessage;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Mono;

@Component
public class McpWebSocketHandler implements WebSocketHandler {
    private static final Logger log = LoggerFactory.getLogger(McpWebSocketHandler.class);
    private final ObjectMapper mapper = new ObjectMapper();
    private final ToolManager toolManager;

    public McpWebSocketHandler(ToolManager toolManager) {
        this.toolManager = toolManager;
    }

    @Override
    public Mono<Void> handle(WebSocketSession session) {
        return session.receive()
                .map(WebSocketMessage::getPayloadAsText)
                .flatMap(payload -> {
                    try {
                        ToolRequest request = mapper.readValue(payload, ToolRequest.class);
                        log.info("Received MCP request: {}", request.getTool());
                        ToolResponse resp = toolManager.handle(request);
                        String out = mapper.writeValueAsString(resp);
                        return session.send(Mono.just(session.textMessage(out)));
                    } catch (Exception e) {
                        log.error("Error handling message", e);
                        ToolResponse err = ToolResponse.error("internal_error", e.getMessage());
                        try {
                            return session.send(Mono.just(session.textMessage(mapper.writeValueAsString(err))));
                        } catch (Exception ex) {
                            return Mono.empty();
                        }
                    }
                })
                .then();
    }
}
