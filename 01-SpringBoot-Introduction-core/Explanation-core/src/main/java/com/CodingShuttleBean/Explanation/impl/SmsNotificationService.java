package com.CodingShuttleBean.Explanation.impl;

import com.CodingShuttleBean.Explanation.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
//@Qualifier("SmsQualif")
//@ConditionalOnProperty(name = "notification.type",  havingValue = "sms")
public class SmsNotificationService implements NotificationService {

    @Override
    public void send(String message){
        System.out.println("Sms sending... "+message);
    }

}
