package com.sample;

import org.springframework.ai.ollama.OllamaChatClient;
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final OllamaChatClient chatClient;
    private final ChatRepository repository;

    public AIService(OllamaChatClient chatClient, ChatRepository repository) {
        this.chatClient = chatClient;
        this.repository = repository;
    }

    public String askAI(String question) {

        String response = chatClient.call(question);

        ChatHistory history = new ChatHistory();
        history.setQuestion(question);
        history.setResponse(response);

        repository.save(history);

        return response;
    }


//    private final ChatClient chatClient;
//
//    public AIService(ChatClient chatClient) {
//        this.chatClient = chatClient;
//    }
//
//    public String askAI(String question) {
//
//        return chatClient.prompt()
//                .system("""
//                    You are a banking assistant.
//
//                    Use the available banking MCP tools
//                    whenever the user asks about transaction
//                    status, refund status or failed FD transactions.
//
//                    Do not invent transaction information.
//                    Use the actual tool response to answer.
//                    """)
//                .user(question)
//                .call()
//                .content();
//    }
}