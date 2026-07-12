package com.njg.liaiagent.demo.invoke;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * @author NJG
 * @version 1.0
 * @date 2026/7/7 22:09
 * @description Spring Ai 框架调用大模型
 */
@Component
public class SpringAiInvoke implements CommandLineRunner {
    @Resource
    private ChatModel dashscopeChatModel;

    @Override
    public void run(String... args) throws Exception {
        AssistantMessage assistantMessage = dashscopeChatModel.call(new Prompt("你好,我是NJG,你能夸夸我吗"))
                .getResult()
                .getOutput();
        System.out.println(assistantMessage.getText());
    }

}
