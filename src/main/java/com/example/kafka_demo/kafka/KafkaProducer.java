package com.example.kafka_demo.kafka;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.protocol.types.Field;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducer {

    private final Logger LOGGER= LoggerFactory.getLogger(KafkaProducer.class);

    private  final KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String message){
        LOGGER.info("Message Sent..{}",message);
        kafkaTemplate.send("topic",message);
    }
}
