package com.expenseTrackerService.UserService.deserializer;

import com.expenseTrackerService.UserService.entities.UserInfoDto;
import org.apache.kafka.common.header.Headers;
import org.apache.kafka.common.serialization.Deserializer;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.ObjectMapper;

import java.nio.ByteBuffer;
import java.util.Map;
import java.util.logging.Logger;

public class UserInfoDeserializer implements Deserializer<UserInfoDto> {



    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        Deserializer.super.configure(configs, isKey);
    }

    @Override
    public UserInfoDto deserialize(String arg0, byte[] arg1) {
        ObjectMapper objectMapper=new ObjectMapper();
        UserInfoDto userInfo=null;
        try {
            userInfo = objectMapper.readValue(arg1, UserInfoDto.class);

        }catch (Exception e){
            System.out.println("Unable to deserialize UserInfoDto "+e);
        }


        return userInfo;
    }

    @Override
    public void close() {
        Deserializer.super.close();
    }
}
