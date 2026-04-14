package com.rambo.schoolManagementSystem;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;

@SpringBootApplication
public class SchoolManagementSystemApplication {
	@Bean
	FirebaseMessaging firebaseMessaging() throws IOException {
		GoogleCredentials googleCredentials=GoogleCredentials.fromStream(new ClassPathResource("notificationtest-17020-firebase-adminsdk-uzdoj-6c512035a8.json").
				getInputStream());
		FirebaseOptions firebaseOptions= FirebaseOptions.builder().setCredentials(googleCredentials).build();
		FirebaseApp firebaseApp=FirebaseApp.initializeApp(firebaseOptions);
		return FirebaseMessaging.getInstance(firebaseApp);
	}

	public static void main(String[] args) {
		SpringApplication.run(SchoolManagementSystemApplication.class, args);
	}

}
