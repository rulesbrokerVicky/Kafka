package com.vicky.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.vicky.kafka.model.Course;

@Service
public class ProducerService {

	@Autowired
	KafkaTemplate<String, Course> kafkaTemplate;
	
	public String sendMessage(Course course) {
		kafkaTemplate.send("testTopic","course",course);
		
		return "Course messgage sent to kafka server";
	}
}
