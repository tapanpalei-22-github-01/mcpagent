package tech.palei.mcpagent.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.palei.mcpagent.model.McpRequest;
import tech.palei.mcpagent.model.McpResponse;
import tech.palei.mcpagent.service.AgentService;

@RestController
@RequestMapping("/agent")
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/ask")
    public ResponseEntity<McpResponse> ask(@RequestBody McpRequest request) {
        return ResponseEntity.ok(agentService.handleRequest(request));
    }
}
