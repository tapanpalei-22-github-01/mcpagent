package tech.palei.mcpagent.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class McpRequest {
    private String action; // e.g. "countWords" or "fetchConfluence"
    private String payload; // text or pageId

    // getters and setters
}
