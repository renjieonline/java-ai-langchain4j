package org.jax.assistant.config;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.http.HttpMcpTransport;
import dev.langchain4j.mcp.client.transport.http.StreamableHttpMcpTransport;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {

//    @Bean
    public McpToolProvider mcpToolProvider() {
        McpClient mcpClient = createMcpClient();

        return McpToolProvider.builder()
                .mcpClients(mcpClient)
                .build();
    }

    private McpClient createMcpClient() {
        McpTransport transport =  new StreamableHttpMcpTransport.Builder()
                .url("https://open.bigmodel.cn/api/mcp/web_search/sse?Authorization=" + System.getenv("BIGMODEL_API_KEY"))
                .logRequests(true)
                .logResponses(true)
                .build();

        return new DefaultMcpClient.Builder()
                .key("MyMCPClient")
                .transport(transport)
                .build();
    }
}
