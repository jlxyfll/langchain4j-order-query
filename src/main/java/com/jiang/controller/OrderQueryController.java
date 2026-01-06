package com.jiang.controller;

/**
 * @projectName: langchain4j-order-query
 * @package: com.jiang.controller
 * @className: OrderQueryController
 * @author: jiang
 * @description: TODO
 * @date: 2026/1/6 21:00
 * @version: 1.0
 */

import com.jiang.service.OrderQueryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderQueryController {

    private final OrderQueryService orderQueryService;

    /**
     * 通用订单查询接口
     * POST /api/order/query
     * Body: {"message": "帮我查一下订单ORD-2024001的状态"}
     */
    @PostMapping("/query")
    public ResponseEntity<Map<String, String>> queryOrder(@RequestBody Map<String, String> request) {
        String userMessage = request.get("message");
        log.info("收到查询请求: {}", userMessage);

        String response = orderQueryService.processQuery(userMessage);

        return ResponseEntity.ok(Map.of(
                "query", userMessage,
                "response", response,
                "status", "success"
        ));
    }

    /**
     * 精确订单查询接口
     * GET /api/order/{orderId}
     */
    @GetMapping("/{orderId}")
    public ResponseEntity<Map<String, String>> getOrder(@PathVariable String orderId,
                                                        @RequestParam(defaultValue = "查询该订单状态") String query) {
        log.info("精确查询请求: orderId={}, query={}", orderId, query);

        String response = orderQueryService.querySpecificOrder(query, orderId);

        return ResponseEntity.ok(Map.of(
                "orderId", orderId,
                "response", response,
                "status", "success"
        ));
    }

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "healthy",
                "service", "order-query-assistant"
        ));
    }
}