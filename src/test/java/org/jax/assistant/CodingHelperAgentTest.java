package org.jax.assistant;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;
import org.jax.assistant.agent.CodingHelperAgent;
import org.jax.assistant.record.Report;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CodingHelperAgentTest {

    @Autowired
    private CodingHelperAgent codingHelperAgent;
    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void testChat() {
        String result = codingHelperAgent.chat("怎么学习 Java？有哪些常见面试题？");
        IO.println(result);
    }

    @Test
    void testChatWithFormattedResponse() {
        Report report = codingHelperAgent.chatForReport("你好，我是程序员Jax，学编程两年半，请帮我制定学习报告");
        IO.println(report);
    }

    @Test
    void testChatWithMcp() {
        Report report = codingHelperAgent.chatForReport("你好，我是程序员Jax，学编程两年半，请帮我制定学习报告");
        IO.println(report);
    }
}
