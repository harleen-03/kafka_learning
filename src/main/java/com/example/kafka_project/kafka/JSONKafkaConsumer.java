package com.example.kafka_project.kafka;

import com.example.kafka_project.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class JSONKafkaConsumer {

    private static final Logger LOGGER= LoggerFactory.getLogger(JSONKafkaConsumer.class);

    @KafkaListener(topics="javaguides_json", groupId = "myGroup")
    public void consume(User data)
    {
       LOGGER.info(String.format("JSON message has been consumed %s", data.toString()));
    }
}
