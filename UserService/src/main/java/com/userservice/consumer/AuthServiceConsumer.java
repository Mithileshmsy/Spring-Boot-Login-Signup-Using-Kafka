package com.userservice.consumer;

import com.userservice.entities.UserInfoDto;
import com.userservice.repository.UserRepository;
import com.userservice.service.UserService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceConsumer {

    private UserService userService;

    public AuthServiceConsumer(UserService userService) {
        this.userService = userService;
    }

    @KafkaListener(topics = "${spring.kafka.topic.json-name}", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(UserInfoDto eventData){
        try {
            userService.createOrUpdateUser(eventData);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
