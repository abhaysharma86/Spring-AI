package com.cdemaker.rolemodelchatclient.controller;

import com.cdemaker.rolemodelchatclient.advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatClientController {

    private final ChatClient chatClient;

    public ChatClientController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    @GetMapping("/chat")
    public String chatClient(@RequestParam("message") String message) {
        return chatClient
                .prompt()
                .options(OpenAiChatOptions.builder()
                        .model(OpenAiApi.ChatModel.GPT_5_CHAT_LATEST).build())
//                .advisors(new TokenUsageAuditAdvisor()) // not good practice using hear
                .user(message)
                .call()
                .content();
    }

}
