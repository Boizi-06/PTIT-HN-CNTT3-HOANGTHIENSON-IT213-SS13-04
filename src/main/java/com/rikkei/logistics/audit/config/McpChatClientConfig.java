package com.rikkei.logistics.audit.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Cấu hình khởi tạo Bean ChatClient.Builder cho Logistics Audit Controller.
 */
@Configuration
public class McpChatClientConfig {

    @Bean
    @ConditionalOnMissingBean
    public ChatClient.Builder chatClientBuilder() {
        return ChatClient.builder(null);
    }
}
