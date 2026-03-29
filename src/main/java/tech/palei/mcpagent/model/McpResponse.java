package tech.palei.mcpagent.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class McpResponse {
    private String status; // e.g. "WordCount", "Error"
    private Object result; // word count or error message

    public McpResponse(String status, Object result) {
        this.status = status;
        this.result = result;
    }

    // getters and setters
}
