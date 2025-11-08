package org.jax.assistant.agent;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import org.jax.assistant.guardrail.SafeInputGuardrail;
import org.jax.assistant.record.Report;
import reactor.core.publisher.Flux;

//@AiService(
//        wiringMode = AiServiceWiringMode.EXPLICIT,
//        chatModel = "qwenChatModel",
//        streamingChatModel = "qwenStreamingChatModel",
//        chatMemoryProvider = "chatMemoryProvider",
//        tools={"interviewQuestionTool"},
//        contentRetriever="codingContentRetriever"
//)
@InputGuardrails({SafeInputGuardrail.class})
public interface CodingHelperAgent {
    @SystemMessage(fromResource = "system-prompt-coding-helper.txt")
    String chat(String query);

    String chat(@MemoryId int memoryId, @UserMessage String query);

    @SystemMessage(fromResource = "system-prompt-coding-helper.txt")
    Flux<String> chat(@MemoryId Long memoryId, @UserMessage String query);

    @SystemMessage(fromResource = "system-prompt-coding-helper.txt")
    Report chatForReport(String userMessage);
}
