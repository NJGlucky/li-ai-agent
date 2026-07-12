package com.njg.liaiagent.app;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class LoveAppTest {
    @Resource
    private LoveApp LoveApp;

    @Test
    void getLoveApp() {
        String chatId = UUID.randomUUID().toString();
        //第一轮对话
        String message = "你好，我叫张三，我今年25岁，我单身，我想要找一个女朋友，但是我不知道该怎么做";
        String annswer = LoveApp.doChat(message, chatId);
        //第二轮对话
        message = "我喜欢的女孩叫小美";
        annswer = LoveApp.doChat(message, chatId);
        Assertions.assertNotNull(annswer);

        //第三轮对话
        message = "我喜欢白的叫什么,我刚给你说了";
        annswer = LoveApp.doChat(message, chatId);
        Assertions.assertNotNull(annswer);
    }
}