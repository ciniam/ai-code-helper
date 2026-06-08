package com.ciniam.aicodehelper.ai.mcp;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.http.HttpMcpTransport;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class McpConfig {

    @Value("${bigmodel.api-key:}")
    private String apiKey;

    @Bean
    public McpToolProvider mcpToolProvider() {
        if (apiKey == null || apiKey.isBlank()) {
            log.warn("bigmodel.api-key 未配置，MCP 功能已禁用");
            return McpToolProvider.builder().build();
        }
        try {
            // 和 MCP 服务通讯
            McpTransport transport = new HttpMcpTransport.Builder()
                    .sseUrl("https://open.bigmodel.cn/api/mcp/web_search/sse?Authorization=" + apiKey)
                    .logRequests(true)
                    .logResponses(true)
                    .build();
            // 创建 MCP 客户端
            McpClient mcpClient = new DefaultMcpClient.Builder()
                    .key("myMcpClient")
                    .transport(transport)
                    .build();
            // 从 MCP 客户端获取工具
            return McpToolProvider.builder()
                    .mcpClients(mcpClient)
                    .build();
        } catch (Exception e) {
            log.warn("MCP 连接失败，禁用 MCP 功能。错误: {}", e.getMessage());
            return McpToolProvider.builder().build();
        }
    }
}
