package com.vicky.kafka.service;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.vicky.kafka.model.Course;

@Service
public class KafkaService {

	
	private String message;
	
	@KafkaListener(topics="test" , groupId = "consumer-group")
	public void consume(Course course) {
		message = course + "got the data from kafka";

	}
	
	public String getMessage() {
		return message;
	}
}
