package com.learninglab.stream.controller;

import com.learninglab.stream.service.MessageSendService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.UUID;

@RestController
@RequestMapping("/stream")
public class Stream2MsgController {

    @Resource
    private MessageSendService messageSendService;

    @RequestMapping("/send/{msg}")
    public Boolean send(@PathVariable("msg") String msg) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", UUID.randomUUID());
        map.put("msg", msg);
        return messageSendService.sendMessage(map);
    }
}
