package com.jiang.config;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * @projectName: langchain4j-order-query
 * @package: com.jiang.config
 * @className: OllamaConfig
 * @author: jiang
 * @description: TODO
 * @date: 2026/1/6 20:57
 * @version: 1.0
 */
@Configuration
public class OllamaConfig {

    @Value("${langchain4j.open-ai.base-url}")
    private String baseUrl;

    @Value("${langchain4j.open-ai.model-name}")
    private String modelName;

    @Value("${langchain4j.open-ai.api-key}")
    private String apiKey;

    @Value("${langchain4j.open-ai.temperature}")
    private Double temperature;

    @Value("${langchain4j.open-ai.timeout}")
    private Long timeout;

    @Bean
    public OpenAiChatModel ollamaChatModel() {
        return OpenAiChatModel.builder()
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .modelName(modelName)
                .temperature(temperature)
                .timeout(Duration.ofSeconds(timeout))
                .build();
    }

    @Bean
    public OpenAiStreamingChatModel ollamaStreamingChatModel() {
        return OpenAiStreamingChatModel.builder()
                .baseUrl(baseUrl)
                .apiKey(apiKey)
                .modelName(modelName)
                .temperature(temperature)
                .timeout(Duration.ofSeconds(timeout))
                .build();
    }
}
