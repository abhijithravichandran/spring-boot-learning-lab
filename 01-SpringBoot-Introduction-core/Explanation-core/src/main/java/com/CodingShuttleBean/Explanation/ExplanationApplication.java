package com.CodingShuttleBean.Explanation;

import com.CodingShuttleBean.Explanation.impl.EmailNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExplanationApplication implements CommandLineRunner {

//	@Autowired
//	PaymentService paymentService;

//	@Autowired
//	NotificationService notificationService; - Avoid this field injection it's bad

	NotificationService notificationService;

//	Constructor injection - Always perferred and used in production
	ExplanationApplication(NotificationService notificationService){
		this.notificationService = notificationService;
	}

//	Here ExplanationApplication depends on NotificationService because it uses it's object.


	public static void main(String[] args) {

		SpringApplication.run(ExplanationApplication.class, args);




//		paymentService.pay(); -> Instead of static - we are using commandLine runner here
	}

	@Override
	public void run(String... args) throws Exception {

//		The run method is from CommandLineRunner and it is allowed to use the object
//		paymentService.pay();

		notificationService.send("hello");
	}
}
