package com.learninglab.stream.service.impl;

import com.learninglab.stream.service.MessageSendService;
import org.springframework.cloud.stream.annotation.EnableBinding;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

@Service
public class MessageSendServiceImpl implements MessageSendService {

    @Override
    public Boolean sendMessage(Map<String, Object> map) {
        Message<Map<String, Object>> message = MessageBuilder.withPayload(map).build();
        return true;
    }
}
