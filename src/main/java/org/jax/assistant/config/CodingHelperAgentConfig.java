package org.jax.assistant.config;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import lombok.RequiredArgsConstructor;
import org.jax.assistant.agent.CodingHelperAgent;
import org.jax.assistant.tool.InterviewQuestionTool;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class CodingHelperAgentConfig {

    private final ChatMemoryProvider chatMemoryProvider;
    private final StreamingChatModel streamingChatModel;
    private final ContentRetriever codingContentRetriever;
//    private final McpToolProvider mcpToolProvider;

    @Bean
    public CodingHelperAgent codingHelperAgent() {
        return AiServices.builder(CodingHelperAgent.class)
                .streamingChatModel(streamingChatModel)
                .chatMemoryProvider(chatMemoryProvider)
                .contentRetriever(codingContentRetriever)
                .tools(new InterviewQuestionTool())
//                .toolProvider(mcpToolProvider)
                .build();
    }
}
