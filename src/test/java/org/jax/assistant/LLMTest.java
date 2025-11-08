package org.jax.assistant;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.community.model.dashscope.WanxImageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.net.URI;

@SpringBootTest
public class LLMTest {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    void testOpenAiDemo() {
        String answer = openAiChatModel.chat("Who are you?");
        IO.println("1: " + answer);
    }

    @Test
    void testQwenDemo() {
        String answer = qwenChatModel.chat("Who are you?");
        IO.println("2: " + answer);
    }

    @Test
    void testImageDemo() {
        WanxImageModel imageModel = WanxImageModel.builder()
                .modelName("wanx2.1-t2i-turbo")
                .apiKey(System.getenv("DASHSCOPE_API_KEY"))
                .build();

        var response = imageModel.generate("a cat is sleeping");
        URI url = response.content().url();
        IO.println(url);
    }
}
