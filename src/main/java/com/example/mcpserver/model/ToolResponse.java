package com.example.mcpserver.model;

import java.util.Map;

public class ToolResponse {
    private String id;
    private boolean success;
    private Map<String, Object> output;
    private String errorCode;
    private String errorMessage;

    public static ToolResponse ok(String id, Map<String,Object> out) {
        ToolResponse r = new ToolResponse();
        r.id = id; r.success = true; r.output = out; return r;
    }
    public static ToolResponse error(String code, String message) {
        ToolResponse r = new ToolResponse(); r.success = false; r.errorCode = code; r.errorMessage = message; return r;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public Map<String, Object> getOutput() { return output; }
    public void setOutput(Map<String, Object> output) { this.output = output; }
    public String getErrorCode() { return errorCode; }
    public void setErrorCode(String errorCode) { this.errorCode = errorCode; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
