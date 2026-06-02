package com.imraninfrared.kakfasb.listeners;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaListeners {

    @KafkaListener(topics = "tickets", groupId = "g1")
    void listener(String data){
        //        pretty much can do anything with this data
        System.out.println("Listener received: " + data);
    }
}
