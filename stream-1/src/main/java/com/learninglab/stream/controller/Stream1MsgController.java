package com.learninglab.stream.controller;

import com.learninglab.stream.service.MessageSendService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/stream")
public class Stream1MsgController {

    @Resource
    private MessageSendService messageSendService;

    @GetMapping("/send/{msg}")
    public Boolean send(@PathVariable("msg") String msg){
        return messageSendService.sendMessage(msg);
    }

}
