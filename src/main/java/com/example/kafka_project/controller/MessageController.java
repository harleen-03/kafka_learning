package com.example.kafka_project.controller;

import com.example.kafka_project.kafka.KafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kafka")
public class MessageController {

    @Autowired
    private KafkaProducer kafkaProducer;

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestParam("message") String message)
    {
      kafkaProducer.sendMessage(message);
      return ResponseEntity.ok("message sent to the topic");
    }


}
