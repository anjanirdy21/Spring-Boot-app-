package com.gprec.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.gprec.demo.model.Message;
import com.gprec.demo.service.MessageService;

@RestController
@RequestMapping("/messages")
public class MessageController {

    @Autowired
    private MessageService service;

    // GET all messages
    @GetMapping
    public List<Message> getAllMessages() {
        return service.getAllMessages();
    }

    // POST message
    @PostMapping
    public Message sendMessage(@RequestParam String sender,
                               @RequestParam String content) {
        return service.sendMessage(sender, content);
    }
}
