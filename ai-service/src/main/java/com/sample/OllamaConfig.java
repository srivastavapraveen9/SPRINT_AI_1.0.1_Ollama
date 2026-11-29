//package com.sample;
//
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.ollama.OllamaChatModel;
//import org.springframework.ai.tool.ToolCallbackProvider;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class OllamaConfig {
//
//    @Bean
//    public ChatClient chatClient(
//            OllamaChatModel chatModel,
//            ToolCallbackProvider mcpToolProvider) {
//
//        return ChatClient.builder(chatModel)
//                .defaultToolCallbacks(
//                        mcpToolProvider.getToolCallbacks()
//                )
//                .build();
//    }
//}
