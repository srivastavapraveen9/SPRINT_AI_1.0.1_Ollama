package com.sample;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@SpringBootApplication
public class McpDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(McpDemoApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider bankingTools(
            McpTools mcpTools) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(mcpTools)
                .build();
    }

    @Bean
    public ApplicationRunner checkTools(
            ToolCallbackProvider bankingTools) {

        return args -> {
            System.out.println("========== REGISTERED MCP TOOLS ==========");

            for (var tool : bankingTools.getToolCallbacks()) {
                System.out.println(
                        tool.getToolDefinition().name()
                );
            }

            System.out.println("===========================================");
        };
    }
}