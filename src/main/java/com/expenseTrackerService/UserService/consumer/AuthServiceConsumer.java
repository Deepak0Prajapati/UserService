package com.expenseTrackerService.UserService.consumer;

import com.expenseTrackerService.UserService.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceConsumer {

    private UserRepository userRepository;

    @Autowired
    AuthServiceConsumer(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @KafkaListener(topics = "${spring.kafka.topic.name}",groupId = "${spring.kafka.consumer.group-id}")
    public void listen(Object eventData){
        try {
            System.out.println("Received event : " + eventData);

        } catch (Exception e) {
            System.out.println("AuthServiceConsumer listen exception while consuming kafka event");
        }
        return;
    }



}
