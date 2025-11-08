package org.jax.assistant.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.jax.assistant.agent.CodingHelperAgent;
import org.jax.assistant.agent.MedicalHelperAgent;
import org.jax.assistant.pojo.ChatForm;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Tag(name = "Jax Agent")
@RestController
@RequiredArgsConstructor
@RequestMapping("/chat")
public class ChatController {

    private final MedicalHelperAgent medicalHelperAgent;
    private final CodingHelperAgent codingHelperAgent;

    @PostMapping("/medical")
    public Flux<String> medicalChat(@RequestBody ChatForm chatForm) {
        return medicalHelperAgent.chat(chatForm.getMemoryId(), chatForm.getMessage());
    }

    @PostMapping("/coding")
    public Flux<String> codingChat(@RequestBody ChatForm chatForm) {
        return codingHelperAgent.chat(chatForm.getMemoryId(), chatForm.getMessage());
    }
}
