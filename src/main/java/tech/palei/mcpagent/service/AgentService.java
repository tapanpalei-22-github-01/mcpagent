package tech.palei.mcpagent.service;

import org.springframework.stereotype.Service;

import reactor.core.publisher.Mono;
import tech.palei.mcpagent.component.ConfluenceConnector;
import tech.palei.mcpagent.component.WordCounter;
import tech.palei.mcpagent.model.Content;
import tech.palei.mcpagent.model.McpRequest;
import tech.palei.mcpagent.model.McpResponse;

@Service
public class AgentService {

    private final ConfluenceConnector confluenceConnector;
    private final WordCounter wordCounter;

    public AgentService(ConfluenceConnector confluenceConnector, WordCounter wordCounter) {
        this.confluenceConnector = confluenceConnector;
        this.wordCounter = wordCounter;
    }

    public McpResponse handleRequest(McpRequest request) {
        switch (request.getAction()) {
            case "countWords":
                int count = wordCounter.countWords(request.getPayload());
                return new McpResponse("WordCount", count);

            case "fetchConfluence":
                // String pageContent = confluenceConnector.fetchPage(request.getPayload());
                Mono<Content> pageContent = confluenceConnector.getContentById(request.getPayload());
                int wordCount = wordCounter.countWords(pageContent.block().getBody().getStorage().getValue());
                return new McpResponse("WordCount", pageContent.block().getBody().getStorage().getValue());

            default:
                return new McpResponse("Error", "Unknown action");
        }
    }
}
