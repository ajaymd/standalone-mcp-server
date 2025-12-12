package com.example.mcpserver.model;

import java.util.Map;

public class ToolRequest {
    private String id;
    private String tool;
    private Map<String, Object> input;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTool() { return tool; }
    public void setTool(String tool) { this.tool = tool; }
    public Map<String, Object> getInput() { return input; }
    public void setInput(Map<String, Object> input) { this.input = input; }
}
