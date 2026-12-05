package com.CodingShuttleBean.Explanation.impl;

import com.CodingShuttleBean.Explanation.NotificationService;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationService implements NotificationService {

    @Override
    public void send(String message){
        System.out.println("Sms sending... "+message);
    }

}
