package com.sample;

//import org.springframework.ai.ollama.OllamaChatClient;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@Slf4j
public class MCPService {

//    private final OllamaChatClient chatClient;
//    private final ChatRepository repository;
//
//    public AIService(OllamaChatClient chatClient, ChatRepository repository) {
//        this.chatClient = chatClient;
//        this.repository = repository;
//    }
//
//    public String askAI(String question) {
//
//        String response = chatClient.call(question);
//
//        ChatHistory history = new ChatHistory();
//        history.setQuestion(question);
//        history.setResponse(response);
//
//        repository.save(history);
//
//        return response;
//    }


    private final ChatClient chatClient;

    public MCPService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public Flux<ServerSentEvent<String>> askAI(String question) {
        log.info("Calling MCP tools");
        StringBuilder response = new StringBuilder();
        return chatClient.prompt()
                .system("""
            You are a banking assistant.

            You have access to these tools:
            - getAllEmpDetails
            - searchTransaction
            - getRefundStatus
            - searchEmployees

            IMPORTANT:
            1. Understand the complete user question.
            2. Identify all tools required to answer it.
            3. Execute every required tool.
            4. If a tool requires information from another tool,
               use the previous tool's result.
            5. Do not skip required tools.
            6. Never invent banking information.
            7. Return one combined final response.
            """)
                .user(question)
                .stream()
                .content()
                .map(chunk -> {
                    response.append(chunk);

                    return ServerSentEvent.<String>builder()
                            .data(response.toString())
                            .build();
                });
    }
}