package com.sample;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@Slf4j
public class OllamaConfig {

    @Bean
    public ChatClient chatClient(
            OllamaChatModel chatModel,
            ToolCallbackProvider mcpToolProvider) {

        ToolCallback[] callbacks =
                mcpToolProvider.getToolCallbacks();

        Arrays.stream(callbacks).forEach(tool ->
                log.info("Registered MCP Tool: {}", tool.getToolDefinition().name())
        );

        return ChatClient.builder(chatModel)
                .defaultToolCallbacks(callbacks)
                .build();
    }
}
