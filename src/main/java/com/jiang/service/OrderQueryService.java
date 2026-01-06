package com.jiang.service;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @projectName: langchain4j-order-query
 * @package: com.jiang.service
 * @className: OrderQueryService
 * @author: jiang
 * @description: TODO
 * @date: 2026/1/6 20:59
 * @version: 1.0
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderQueryService {

    private final OpenAiChatModel ollamaChatModel;
    private final OpenAiStreamingChatModel ollamaStreamingChatModel;
    private final OrderService orderService;

    private OrderQueryAssistant assistant;

    @PostConstruct
    public void init() {
        log.info("初始化OrderQueryAssistant...");

        // 构建AI服务，注册工具和记忆功能
        this.assistant = AiServices.builder(OrderQueryAssistant.class)
                .chatModel(ollamaChatModel)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(100)) // 保留最近10条消息
                .tools(orderService) // 注册订单服务中的所有@Tool方法
                .build();

        log.info("OrderQueryAssistant初始化完成");
    }

    /**
     * 处理用户查询
     */
    public String processQuery(String userMessage) {
        log.info("接收用户查询: {}", userMessage);

        try {
            // 调用AI服务，自动处理工具调用
            String response = assistant.chat(userMessage);
            log.info("AI回复: {}", response);
            return response;
        } catch (Exception e) {
            log.error("处理查询失败", e);
            return "抱歉，处理您的查询时出现错误: " + e.getMessage();
        }
    }

    /**
     * 带订单ID的精确查询
     */
    public String querySpecificOrder(String query, String orderId) {
        log.info("精确查询订单: orderId={}", orderId);

        try {
            String response = assistant.queryOrder(query, orderId);
            log.info("AI精确回复: {}", response);
            return response;
        } catch (Exception e) {
            log.error("精确查询失败", e);
            return "抱歉，查询订单失败: " + e.getMessage();
        }
    }
}