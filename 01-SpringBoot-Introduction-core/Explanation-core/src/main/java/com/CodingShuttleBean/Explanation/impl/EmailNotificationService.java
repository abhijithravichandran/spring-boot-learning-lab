package com.CodingShuttleBean.Explanation.impl;

import com.CodingShuttleBean.Explanation.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

//@Primary
@Service
//@Qualifier("EmailQualif")
//@ConditionalOnProperty(name = "notification.type", havingValue = "Email")
public class EmailNotificationService implements NotificationService {

    @Override
    public void send(String message){
        System.out.println("Email sending... "+ message);
    }
}

