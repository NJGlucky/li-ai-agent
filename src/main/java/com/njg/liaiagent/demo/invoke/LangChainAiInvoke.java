package com.njg.liaiagent.demo.invoke;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import org.springframework.ai.chat.model.ChatModel;

/**
 * @author NJG
 * @version 1.0
 * @date 2026/7/8 0:32
 * @description LangChain4j 调用大模型
 */
public class LangChainAiInvoke {

    public static void main(String[] args) {
        QwenChatModel qwenChatModel = QwenChatModel.builder()
                .apiKey(TestApiKey.ApiKey)
                .modelName("qwen-plus")
                .build();
        String answer = qwenChatModel.chat("你好呀,我是一个ai开发的新人 ");
        System.out.println(answer);
    }
}
