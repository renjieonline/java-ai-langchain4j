package org.jax.assistant.agent;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import org.jax.assistant.guardrail.SafeInputGuardrail;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,
        streamingChatModel = "qwenStreamingChatModel",
        chatMemoryProvider = "chatMemoryProvider",
        tools="appointmentTools",
        contentRetriever="medicalContentRetriever"
)
@InputGuardrails({SafeInputGuardrail.class})
public interface MedicalHelperAgent {

    @SystemMessage(fromResource = "system-prompt-medical-service.txt")
    Flux<String> chat(@MemoryId Long memoryId, @UserMessage String query);
}
