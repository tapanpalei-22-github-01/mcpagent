package tech.palei.mcpagent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class McpagentApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpagentApplication.class, args);
	}

	// add this bean so WebClient.Builder can be injected
	@Bean
	public WebClient.Builder webClientBuilder() {
		return WebClient.builder();
	}
}
