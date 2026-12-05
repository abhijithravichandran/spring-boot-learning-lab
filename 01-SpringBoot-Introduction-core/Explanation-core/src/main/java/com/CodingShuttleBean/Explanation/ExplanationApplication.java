package com.CodingShuttleBean.Explanation;

import com.CodingShuttleBean.Explanation.impl.EmailNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class ExplanationApplication implements CommandLineRunner {



//	@Autowired
//	NotificationService notificationService; - Avoid this field injection it's bad

//	NotificationService notificationService;
//
////	Constructor injection - Always perferred and used in production
//	ExplanationApplication(@Qualifier("SmsQualif") NotificationService notificationService){
//		this.notificationService = notificationService;
//	}

//	Here ExplanationApplication depends on NotificationService because it uses it's object.

	@Autowired
	Map<String,NotificationService> notificationServiceMap = new HashMap<>();




	public static void main(String[] args) {

		SpringApplication.run(ExplanationApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {

		for(var notificationService: notificationServiceMap.entrySet()){
			System.out.println(notificationService.getKey());
			notificationService.getValue().send("Hello");
		}


	}
}
