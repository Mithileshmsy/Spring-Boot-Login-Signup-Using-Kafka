package com.userservice.deserializer;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.userservice.entities.UserInfoDto;
import org.apache.kafka.common.serialization.Deserializer;

import java.io.IOException;
import java.util.Map;

public class UserInfoDtoDeserializer implements Deserializer<UserInfoDto> {
    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
    }

    @Override
    public UserInfoDto deserialize(String topic, byte[] data){
        UserInfoDto userInfoDto = null;
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            userInfoDto = objectMapper.readValue(data,UserInfoDto.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userInfoDto;
    }

}
