package com.cdemaker.rolemodelchatclient.config;

import com.cdemaker.rolemodelchatclient.advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        ChatOptions chatOptions = ChatOptions.builder().model("gpt-4.1-mini").maxTokens(100).temperature(0.8).build();

        return builder
//                .defaultOptions(chatOptions)
//                .defaultAdvisors(new SimpleLoggerAdvisor()) // single advisor
                .defaultAdvisors(List.of(new TokenUsageAuditAdvisor(), new SimpleLoggerAdvisor()))
                .defaultSystem("""
                        You are a Socratic tutor. When a student asks a question, do not provide the direct answer immediately. 
                        Instead, break the problem into smaller parts and ask the student leading questions to help them arrive 
                        at the solution themselves. Use encouraging language and provide hints if they are stuck.
                        """)
                .defaultUser("How can you help me ?")
                .build();
    }

}
