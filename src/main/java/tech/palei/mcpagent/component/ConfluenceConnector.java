package tech.palei.mcpagent.component;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;
import tech.palei.mcpagent.model.Content;

@Component
public class ConfluenceConnector {
    private static final String BASE_URL = "https://tapankumar22.atlassian.net/wiki/rest/api/content";
    private static final String APTIOKEN = "place the token here";
    private static final String EMAIL = "tapankumar.22@gmail.com"; // Atlassian account email

    private final WebClient webClient;

    // Encode Basic Auth credentials
    String auth = EMAIL + ":" + APTIOKEN;
    String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));

    public ConfluenceConnector(WebClient.Builder builder) {
        this.webClient = builder.baseUrl(BASE_URL)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Basic " + encodedAuth)
                .defaultHeader(HttpHeaders.ACCEPT, "application/json")
                .build();
    }

    public String fetchPage(String pageId) {
        return webClient.get()
                .uri("/{id}?expand=body.storage", pageId)
                .header("Authorization", "Bearer " + API_TOKEN)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public Mono<Content> getContentById(String id) {
        return webClient.get()
                .uri("/{id}?expand=body.storage", id)
                .retrieve()
                .onStatus(statusCode -> statusCode.is4xxClientError(), resp -> {
                    if (resp.statusCode() == HttpStatus.NOT_FOUND) {
                        // either return Mono.empty(), a custom exception, etc.
                        return Mono.error(new IllegalArgumentException("Content not found: " + id));
                    }
                    return resp.createException();
                })
                .bodyToMono(Content.class);
    }

}
