package com.example.mcpserver.service;

import com.example.mcpserver.model.ToolRequest;
import com.example.mcpserver.model.ToolResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ToolManager {
    private static final Logger log = LoggerFactory.getLogger(ToolManager.class);
    private final SpringBootProxyClient proxy;

    public ToolManager(SpringBootProxyClient proxy) {
        this.proxy = proxy;
    }

    public ToolResponse handle(ToolRequest req) {
        try {
            switch (req.getTool()) {
                case "query_db":
                    Map<String,Object> dbResult = proxy.queryDb((String)req.getInput().get("sql"));
                    return ToolResponse.ok(req.getId(), dbResult);
                case "read_logs":
                    Map<String,Object> logs = proxy.readLogs((String)req.getInput().getOrDefault("path","/var/log/app.log"));
                    return ToolResponse.ok(req.getId(), logs);
                case "call_service":
                    String svc = (String) req.getInput().get("service");
                    Map<String,Object> svcResp = proxy.callService(svc, req.getInput());
                    return ToolResponse.ok(req.getId(), svcResp);
                default:
                    return ToolResponse.error("unknown_tool","Tool not found: " + req.getTool());
            }
        } catch (Exception e) {
            log.error("Tool handling error", e);
            return ToolResponse.error("tool_error", e.getMessage());
        }
    }
}
